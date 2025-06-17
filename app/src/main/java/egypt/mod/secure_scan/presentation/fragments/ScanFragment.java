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
    private OnBackPressedCallback callback;


    // Launcher for requesting camera permission
    private final ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if ((isGranted)) {
                    startQrCodeScanner();
                } else {
                    // handle permission dined
                }
            });

    // Launcher for QR code scanning
    private final ActivityResultLauncher<ScanOptions> qrCodeLauncher =
            registerForActivityResult(new ScanContract(), result -> {
                if (result.getContents() != null) {
                    Log.i("JOOO", "scan result = " + result.getContents());
                    try {
                        visitorId = Long.parseLong(result.getContents());
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                    viewModel.validateQrCodeResult(result.getContents());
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
        binding.setLifecycleOwner(this);
        setupSpinner();

        binding.locationsSpinner.setEnabled(false);
        binding.locationsSpinner.setClickable(false);

        // observe scan status
        viewModel.getScanState().observe(getViewLifecycleOwner(), state -> {
            if (state instanceof ScanVerificationLoadingState) {
                binding.scanResultTv.setVisibility(View.INVISIBLE);
                binding.scanProgressbar.setVisibility(View.VISIBLE);
            } else if (state instanceof ScanVerificationErrorState) {
                binding.scanProgressbar.setVisibility(View.INVISIBLE);
                binding.scanResultTv.setText("Error");
                binding.scanResultTv.setTextColor(Color.RED);
                binding.scanResultTv.setVisibility(View.VISIBLE);
            } else if (state instanceof ScanVerificationSuccessState) {
                binding.scanResultTv.setText("Valid");
                binding.scanResultTv.setVisibility(View.VISIBLE);
                viewModel.visitor.observe(getViewLifecycleOwner(), visitor -> {
                    if (visitor != null) {
                        navigateToVisitorScreen();

                    }
                });
            }

        });

        requireActivity().getOnBackPressedDispatcher().addCallback(requireActivity(), new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                requireActivity().moveTaskToBack(true);
            }
        });


        //observe for location list
        viewModel.getLocationList().observe(getViewLifecycleOwner(), locationList -> {
            if (locationList != null && !locationList.isEmpty()) {
                List<String> locationNames = new ArrayList<>();
                for (Location location : locationList) {
                    locationNames.add(location.getLocationName());
                }
                ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        requireContext(),
                        android.R.layout.simple_spinner_item,
                        locationNames
                );
                adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
                binding.locationsSpinner.setAdapter(adapter);
            }
        });

        viewModel.getSelectedLocation().observe(getViewLifecycleOwner(), location -> {
            List<Location> locations = viewModel.getLocationList().getValue();
            if (locations != null) {
                if (location != null) {
                    // Set selection to the default one
                    for (int i = 0; i < locations.size(); i++) {
                        if (locations.get(i).getLocationId() == location.getLocationId()) {
                            locationId = locations.get(i).getLocationId();
                            binding.locationsSpinner.setSelection(i);
                            break;
                        }
                    }
                } else {
                    // Default location not set → select hint item or position 0
                    locationId = locations.get(0).getLocationId();
                    binding.locationsSpinner.setSelection(0);
                    viewModel.setSelectedLocation(locations.get(0));
                    viewModel.updateDefaultLocation(locations.get(0).getLocationId());
                }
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
                binding.scanResultTv.setVisibility(View.VISIBLE);
                binding.scanResultTv.setTextColor(Color.RED);
                binding.scanResultTv.setText("Please save your location");
            }

        });

        binding.scanScreenUpdateBtn.setOnClickListener(v -> {
            if (viewModel.getSelectedLocation().getValue() != null) {
                viewModel.updateDefaultLocation(viewModel.getSelectedLocation().getValue().getLocationId());
            }
            binding.locationsSpinner.setClickable(false);
            binding.locationsSpinner.setEnabled(false);
            binding.scanScreenUpdateBtn.setVisibility(View.INVISIBLE);
            binding.editSpinnerIcon.setVisibility(View.VISIBLE);
            binding.scanResultTv.setVisibility(View.INVISIBLE);
        });
        binding.editSpinnerIcon.setOnClickListener(v -> {
            binding.locationsSpinner.setClickable(true);
            binding.locationsSpinner.setEnabled(true);
            binding.scanScreenUpdateBtn.setVisibility(View.VISIBLE);
            binding.editSpinnerIcon.setVisibility(View.INVISIBLE);
        });

    }


    private void setupSpinner() {
        binding.locationsSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                List<Location> locations = viewModel.getLocationList().getValue();
                if (locations != null && position >= 0 && position < locations.size()) {
                    locationId = locations.get(position).getLocationId();
                    viewModel.setSelectedLocation(locations.get(position));
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                viewModel.setSelectedLocation(null);
            }
        });
        Log.i("Joo", "Setup spinner");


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
        options.setPrompt("Scan a QR code");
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
                    .setPopUpTo(R.id.FScan, false) // false = keep it
                    .build());
        }
    }

}
