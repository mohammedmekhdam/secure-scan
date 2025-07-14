package egypt.mod.secure_scan.presentation.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavDestination;

import dagger.hilt.android.AndroidEntryPoint;
import egypt.mod.secure_scan.R;
import egypt.mod.secure_scan.databinding.FragmentLoginBinding;
import egypt.mod.secure_scan.presentation.sharedView.BaseFragment;
import egypt.mod.secure_scan.presentation.utils.LoginState.LoginErrorState;
import egypt.mod.secure_scan.presentation.utils.LoginState.LoginLoadingState;
import egypt.mod.secure_scan.presentation.utils.LoginState.LoginSuccessState;
import egypt.mod.secure_scan.presentation.viewModels.LoginViewModel;

@AndroidEntryPoint
public class LoginFragment extends BaseFragment<FragmentLoginBinding> {
    private LoginViewModel viewModel;
    private String username = "";
    private String password = "";
    private NavDestination destination;

    public LoginFragment() {
        super(R.layout.fragment_login);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initViewModel();
    }

    private void initViewModel() {
        viewModel = new ViewModelProvider(this).get(LoginViewModel.class);
        viewModel.loginState.observe(this, loginState -> {
            if (loginState instanceof LoginLoadingState) {
                showLoadingState();
            } else if (loginState instanceof LoginErrorState) {
                showErrorState();
            } else if (loginState instanceof LoginSuccessState) {
                navigateToScanScreen();
            }
        });
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.setViewModel(viewModel);
        binding.setLifecycleOwner(this);
    }

    @Override
    protected void initViews() {
        super.initViews();

        binding.usernameEt.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                username = s.toString().trim();
                clearError();
            }
        });

        binding.passwordEt.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                password = s.toString();
                clearError();
            }
        });

        binding.loginBtn.setOnClickListener(view -> {
            if (validateInputs()) {
                viewModel.login(username, password);
            }
        });
    }

    private boolean validateInputs() {
        if (username.isEmpty()) {
            binding.loginErrorTv.setText("* Username cannot be empty");
            binding.loginErrorTv.setVisibility(View.VISIBLE);
            return false;
        }
        if (password.isEmpty()) {
            binding.loginErrorTv.setText("* Password cannot be empty");
            binding.loginErrorTv.setVisibility(View.VISIBLE);
            return false;
        }
        binding.loginErrorTv.setVisibility(View.GONE);
        return true;
    }

    private void clearError() {
        binding.loginErrorTv.setVisibility(View.GONE);
    }

    private void showLoadingState() {
        binding.loginBtn.setVisibility(View.GONE);
        binding.loginProgressbar.setVisibility(View.VISIBLE);
        binding.loginErrorTv.setVisibility(View.GONE);
    }

    private void showErrorState() {
        binding.loginProgressbar.setVisibility(View.GONE);
        binding.loginBtn.setVisibility(View.VISIBLE);
        binding.loginErrorTv.setText("* Incorrect username or password");
        binding.loginErrorTv.setVisibility(View.VISIBLE);
    }

    private void navigateToScanScreen() {
        if (destination == null) destination = mNavController.getCurrentDestination();
        if (destination != null && destination.getId() == R.id.FLogin) {
            mNavController.clearBackStack(R.id.FLogin);
            mNavController.navigate(R.id.action_FLogin_to_FSecureScan);
        }
    }
}
