package egypt.mod.secure_scan.presentation.fragments;


import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavDestination;

import java.util.ArrayList;
import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;
import egypt.mod.secure_scan.R;
import egypt.mod.secure_scan.data.datasource.local.db.entity.Action;
import egypt.mod.secure_scan.databinding.FragmentProfileBinding;
import egypt.mod.secure_scan.domain.model.Visitor;
import egypt.mod.secure_scan.presentation.sharedView.BaseFragment;
import egypt.mod.secure_scan.presentation.utils.UpdateState.UpdateErrorState;
import egypt.mod.secure_scan.presentation.utils.UpdateState.UpdateLoadingState;
import egypt.mod.secure_scan.presentation.utils.UpdateState.UpdateSuccessState;
import egypt.mod.secure_scan.presentation.viewModels.ScanViewModel;

@AndroidEntryPoint
public class ProfileFragment extends BaseFragment<FragmentProfileBinding> {
    private ScanViewModel scanViewModel;
    private NavDestination destination;
    private Long actionId, visitorId, locationId, operatorId;

    public ProfileFragment() {
        super(R.layout.fragment_profile);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        scanViewModel = new ViewModelProvider(requireActivity()).get(ScanViewModel.class);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initArguments();
        bindViewModel();
        setupSpinner();
        observeActions();
        observeLocation();
        observeUpdateState();
        setupBackPressedHandler();
    }

    private void initArguments() {
        Bundle args = getArguments();
        if (args != null) {
            locationId = ProfileFragmentArgs.fromBundle(args).getLocationId();
            visitorId = ProfileFragmentArgs.fromBundle(args).getVisitorId();
        }
        operatorId = scanViewModel.getOperatorId();
    }

    private void bindViewModel() {
        scanViewModel.visitor.observe(getViewLifecycleOwner(), visitor -> {
            if (visitor != null) {
                binding.setVisitor(visitor);
            }
        });
        binding.setViewModel(scanViewModel);
        binding.setLifecycleOwner(getViewLifecycleOwner());
    }

    private void observeActions() {
        scanViewModel.actions.observe(getViewLifecycleOwner(), actions -> {
            if (actions != null) {
                List<String> names = new ArrayList<>();
                for (Action action : actions) {
                    names.add(action.getName());
                }
                ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        requireContext(),
                        android.R.layout.simple_spinner_item,
                        names
                );
                adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
                binding.actionsSpinner.setAdapter(adapter);
            }
        });
    }

    private void observeLocation() {
        scanViewModel.getSelectedLocation().observe(getViewLifecycleOwner(), location ->
                binding.setLocation(location));
    }

    private void observeUpdateState() {
        scanViewModel.updateState.observe(getViewLifecycleOwner(), updateState -> {
            if (updateState instanceof UpdateLoadingState) {
                binding.vistorScreenUpdateBtn.setVisibility(View.GONE);
                binding.updateProgressbar.setVisibility(View.VISIBLE);
            } else if (updateState instanceof UpdateErrorState) {
                binding.updateProgressbar.setVisibility(View.GONE);
                binding.vistorScreenUpdateBtn.setVisibility(View.VISIBLE);
                showAlertDialog("Error", "Error during update", true, null);
            } else if (updateState instanceof UpdateSuccessState) {
                binding.updateProgressbar.setVisibility(View.GONE);
                showAlertDialog("Success", "Updated successfully", false, (dialog, which) -> {
                    dialog.dismiss();
                    scanViewModel.clearData();
                    navigateToScanScreen();
                });
            }
        });
    }

    private void showAlertDialog(String title, String message, boolean cancelable, AlertDialog.OnClickListener positiveListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext())
                .setTitle(title)
                .setMessage(message)
                .setCancelable(cancelable);

        if (positiveListener != null) {
            builder.setPositiveButton("OK", positiveListener);
        } else {
            builder.setPositiveButton("OK", null);
        }
        builder.show();
    }

    private void setupBackPressedHandler() {
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                new AlertDialog.Builder(requireContext())
                        .setTitle("Warning")
                        .setMessage("Are you sure you want back without update?")
                        .setCancelable(false)
                        .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                        .setPositiveButton("OK", (dialog, which) -> {
                            dialog.dismiss();
                            scanViewModel.clearData();
                            mNavController.popBackStack();
                        })
                        .show();
            }
        });
    }

    @Override
    protected void initViews() {
        super.initViews();
        binding.vistorScreenUpdateBtn.setOnClickListener(v -> {
            if (visitorId != null && locationId != null && actionId != null && operatorId != null) {
                scanViewModel.updateVisitorData(visitorId, locationId, actionId, operatorId);
            }
        });
    }

    private void setupSpinner() {
        binding.actionsSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                List<Action> actions = scanViewModel.actions.getValue();
                if (actions != null && position >= 0 && position < actions.size()) {
                    actionId = actions.get(position).getActionId();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                List<Action> actions = scanViewModel.actions.getValue();
                if (actions != null && !actions.isEmpty()) {
                    actionId = actions.get(0).getActionId();
                }
            }
        });
    }

    private void navigateToScanScreen() {
        if (destination == null) destination = mNavController.getCurrentDestination();
        if (destination != null && destination.getId() == R.id.FProfile) {
            mNavController.popBackStack();
        }
    }
}