package egypt.mod.secure_scan.presentation.fragments;

import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavDestination;
import androidx.navigation.NavDirections;
import androidx.navigation.NavOptions;

import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

import java.util.ArrayList;
import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;
import egypt.mod.secure_scan.R;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Location;
import egypt.mod.secure_scan.databinding.FragmentScanBinding;
import egypt.mod.secure_scan.presentation.sharedView.BaseFragment;
import egypt.mod.secure_scan.presentation.utils.MyCaptureActivity;
import egypt.mod.secure_scan.presentation.utils.ScanState.ScanVerificationErrorState;
import egypt.mod.secure_scan.presentation.utils.ScanState.ScanVerificationLoadingState;
import egypt.mod.secure_scan.presentation.utils.ScanState.ScanVerificationSuccessState;
import egypt.mod.secure_scan.presentation.viewModels.ScanViewModel;

@AndroidEntryPoint
public class ScanFragment extends BaseFragment<FragmentScanBinding> {
    private ScanViewModel viewModel;
    private NavDestination destination;
    private Long locationId, visitorId;

    private final ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    startQrCodeScanner();
                }
            });

    private final ActivityResultLauncher<ScanOptions> qrCodeLauncher =
            registerForActivityResult(new ScanContract(), result -> {
                String contents = result.getContents();
                if (contents != null) {
                    Log.i("ScanFragment", "Scan result: " + contents);
                    try {
                        visitorId = Long.parseLong(contents);
                        viewModel.validateQrCodeResult(contents);
                    } catch (NumberFormatException e) {
                        showInvalidQrCodeMessage();
                    }
                }
            });

    public ScanFragment() {
        super(R.layout.fragment_scan);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(ScanViewModel.class);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.setViewModel(viewModel);
        binding.setLifecycleOwner(getViewLifecycleOwner());
        setupSpinner();
        disableLocationSpinner();

        observeScanState();
        observeLocationList();
        observeSelectedLocation();

        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                requireActivity().moveTaskToBack(true);
            }
        });
    }

    @Override
    protected void initViews() {
        super.initViews();

        binding.scanBtn.setOnClickListener(view -> {
            if (binding.scanScreenUpdateBtn.getVisibility() != View.VISIBLE) {
                checkCameraPermissionAndScan();
            } else {
                showSaveLocationMessage();
            }
        });

        binding.scanScreenUpdateBtn.setOnClickListener(v -> {
            Location selectedLocation = viewModel.getSelectedLocation().getValue();
            if (selectedLocation != null) {
                viewModel.updateDefaultLocation(selectedLocation);
            }
            disableLocationSpinner();
            binding.scanScreenUpdateBtn.setVisibility(View.INVISIBLE);
            binding.editSpinnerIcon.setVisibility(View.VISIBLE);
            binding.scanResultTv.setVisibility(View.INVISIBLE);
        });

        binding.editSpinnerIcon.setOnClickListener(v -> {
            enableLocationSpinner();
            binding.scanScreenUpdateBtn.setVisibility(View.VISIBLE);
            binding.editSpinnerIcon.setVisibility(View.INVISIBLE);
        });
    }

    private void setupSpinner() {
        binding.locationsSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                List<Location> locations = viewModel.locationList.getValue();
                if (locations != null && position >= 0 && position < locations.size()) {
                    Location selected = locations.get(position);
                    if (!selected.equals(viewModel.getSelectedLocation().getValue())) {
                        locationId = selected.getLocationId();
                        viewModel.setSelectedLocation(selected);
                    } else if (viewModel.getSelectedLocation().getValue() != null) {
                        locationId = viewModel.getSelectedLocation().getValue().getLocationId();
                    }
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                viewModel.setSelectedLocation(null);
            }
        });
    }

    private void observeScanState() {
        viewModel.scanState.observe(getViewLifecycleOwner(), state -> {
            if (state instanceof ScanVerificationLoadingState) {
                binding.scanResultTv.setVisibility(View.INVISIBLE);
                binding.scanProgressbar.setVisibility(View.VISIBLE);
                binding.scanBtn.setEnabled(false);
                binding.editSpinnerIcon.setClickable(false);
            } else if (state instanceof ScanVerificationErrorState) {
                binding.scanProgressbar.setVisibility(View.INVISIBLE);
                binding.scanResultTv.setText(R.string.scan_error);
                binding.scanResultTv.setVisibility(View.VISIBLE);
                binding.scanBtn.setEnabled(true);
                binding.editSpinnerIcon.setClickable(true);
            } else if (state instanceof ScanVerificationSuccessState) {
                viewModel.visitor.observe(getViewLifecycleOwner(), visitor -> {
                    binding.scanBtn.setEnabled(true);
                    binding.scanProgressbar.setVisibility(View.INVISIBLE);
                    binding.scanResultTv.setVisibility(View.VISIBLE);
                    binding.scanResultTv.setTextColor(Color.GREEN);
                    binding.scanResultTv.setText(R.string.visitor_verified);
                    binding.editSpinnerIcon.setClickable(true);
                    if (visitor != null) {
                        navigateToVisitorScreen();
                    }
                });
            }
        });
    }

    private void observeLocationList() {
        viewModel.locationList.observe(getViewLifecycleOwner(), locationList -> {
            if (locationList != null && !locationList.isEmpty()) {
                List<String> locationNames = new ArrayList<>();
                for (Location location : locationList) {
                    locationNames.add(location.getLocationName());
                    if (location.isDefault()) {
                        viewModel.setSelectedLocation(location);
                    }
                }
                ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        requireContext(),
                        R.layout.spinner_item,
                        locationNames
                );
                adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
                binding.locationsSpinner.setAdapter(adapter);
            }
        });
    }

    private void observeSelectedLocation() {
        viewModel.getSelectedLocation().observe(getViewLifecycleOwner(), location -> {
            List<Location> locations = viewModel.locationList.getValue();
            if (locations != null) {
                if (location != null) {
                    for (int i = 0; i < locations.size(); i++) {
                        if (locations.get(i).getLocationId() == location.getLocationId()) {
                            locationId = locations.get(i).getLocationId();
                            binding.locationsSpinner.setSelection(i);
                            break;
                        }
                    }
                } else {
                    locationId = locations.get(0).getLocationId();
                    binding.locationsSpinner.setSelection(0);
                    viewModel.setSelectedLocation(locations.get(0));
                    viewModel.updateDefaultLocation(locations.get(0));
                }
            }
        });
    }

    private void checkCameraPermissionAndScan() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED) {
            startQrCodeScanner();
        } else {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA);
        }
    }

    private void startQrCodeScanner() {
        ScanOptions options = new ScanOptions();
        options.setPrompt(getString(R.string.scan_qr_prompt));
        options.setBeepEnabled(true);
        options.setOrientationLocked(true);
        options.setCaptureActivity(MyCaptureActivity.class);
        qrCodeLauncher.launch(options);
    }

    private void navigateToVisitorScreen() {
        if (destination == null) destination = mNavController.getCurrentDestination();
        if (destination != null && destination.getId() == R.id.FScan
                && locationId != null && visitorId != null) {
            NavDirections action = ScanFragmentDirections.actionFScanToFVisitorScreen(visitorId, locationId);
            mNavController.navigate(action, new NavOptions.Builder()
                    .setPopUpTo(R.id.FScan, false)
                    .build());
        }
    }

    private void enableLocationSpinner() {
        binding.locationsSpinner.setEnabled(true);
        binding.locationsSpinner.setClickable(true);
    }

    private void disableLocationSpinner() {
        binding.locationsSpinner.setEnabled(false);
        binding.locationsSpinner.setClickable(false);
    }

    private void showInvalidQrCodeMessage() {
        binding.scanResultTv.setVisibility(View.VISIBLE);
        binding.scanResultTv.setText(R.string.invalid_qr_code);
    }

    private void showSaveLocationMessage() {
        binding.scanResultTv.setVisibility(View.VISIBLE);
        binding.scanResultTv.setText(R.string.save_location_prompt);
    }
}

