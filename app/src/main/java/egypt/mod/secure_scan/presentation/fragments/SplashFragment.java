package egypt.mod.secure_scan.presentation.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavDestination;
import androidx.navigation.NavDirections;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;
import egypt.mod.secure_scan.R;
import egypt.mod.secure_scan.databinding.FragmentSplashBinding;
import egypt.mod.secure_scan.presentation.sharedView.BaseFragment;
import egypt.mod.secure_scan.utils.SharedPreferencesUtil;

@AndroidEntryPoint
public class SplashFragment extends BaseFragment<FragmentSplashBinding> {
    @Inject
    SharedPreferencesUtil preferences;
    //    private SplashViewModel viewModel;
    private NavDestination destination;


    public SplashFragment() {
        super(R.layout.fragment_splash);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ImageView loge  = binding.backgroundView;
        Animation animation = android.view.animation.AnimationUtils.loadAnimation(requireContext(), R.anim.background_anim);
        loge.startAnimation(animation);

        navigateFromSplash();
    }

    private void navigateFromSplash() {
        long operatorId = preferences.getOperatorId();

        if (destination == null) {
            destination = mNavController.getCurrentDestination();
        }

        if (destination == null || destination.getId() != R.id.FSplash) {
            return;
        }

        NavDirections action = (operatorId == -1)
                ? SplashFragmentDirections.actionFSplashToFLogin()
                : SplashFragmentDirections.actionFSplashToFScan();

        mNavController.navigate(action);
    }
}
