package egypt.mod.secure_scan.presentation.sharedView;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import egypt.mod.secure_scan.R;


/**
 * BaseFragmentJava is an abstract class that extends Fragment.
 * It provides a base for fragments in the application with common functionality.
 *
 * @param <DB> The type of ViewDataBinding
 */
public class BaseFragment<DB extends ViewDataBinding> extends Fragment {

    protected DB binding;

    protected NavController mNavController;


    /**
     * Constructor for BaseFragmentJava.
     *
     * @param layoutId The layout resource ID of the fragment
     */
    public BaseFragment(@LayoutRes int layoutId) {
        super(layoutId);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mNavController = Navigation.findNavController(requireActivity(), R.id.nav_host_fragment);
        initDataBinding();
        initViews();
        bind();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

//        if (getView() != null && keyBoardHelper != null)
//            keyBoardHelper.hideKeyboard(getView().getWindowToken());
        binding = null;
    }

    /**
     * Initializes the data binding.
     */
    private void initDataBinding() {
        if (getView() != null) binding = DataBindingUtil.bind(getView());
    }

    /**
     * Initialize views.
     * This method should be overridden in subclasses to initialize views.
     */
    protected void initViews() {
    }

    /**
     * Bind data to views.
     * This method should be overridden in subclasses to bind data to views.
     */
    protected void bind() {
    }

    /**
     * Attach listeners to views.
     * This method should be overridden in subclasses to attach listeners to views.
     */
    protected void attachListeners() {
    }

    /**
     * Shows a Toast with the given message.
     *
     * @param msg The message to show in the Toast.
     */
    public void showToast(String msg) {
        Toast.makeText(getContext(), msg, Toast.LENGTH_SHORT).show();
    }

    /**
     * Shows a Toast with the given message.
     *
     * @param msg The resource ID of the message to show in the Toast.
     */
    public void showToast(int msg) {
        Toast.makeText(getContext(), getString(msg), Toast.LENGTH_LONG).show();
    }

    @Override
    public void onStart() {
        super.onStart();
        attachListeners();
    }
}