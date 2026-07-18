package com.rnd.secure_scan.presentation.viewModels;


import android.annotation.SuppressLint;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;
import com.rnd.secure_scan.domain.repository.OperatorRepo;
import com.rnd.secure_scan.presentation.utils.LoginState.LoginErrorState;
import com.rnd.secure_scan.presentation.utils.LoginState.LoginLoadingState;
import com.rnd.secure_scan.presentation.utils.LoginState.LoginState;
import com.rnd.secure_scan.presentation.utils.LoginState.LoginSuccessState;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;

@HiltViewModel
public class LoginViewModel extends ViewModel {
    private final OperatorRepo operatorRepo;
    private final CompositeDisposable disposables = new CompositeDisposable();
    private final MutableLiveData<LoginState> _loginState = new MutableLiveData<>();
    public LiveData<LoginState> loginState = _loginState;

    @Inject
    public LoginViewModel(OperatorRepo operatorRepo) {
        this.operatorRepo = operatorRepo;
    }

    /**
     * Initiates the login process with the provided username and password.
     *
     * @param username The username for login.
     * @param password The password for login.
     */

    @SuppressLint("CheckResult")
    public void login(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            _loginState.postValue(new LoginErrorState("Username must not be empty"));
            return;
        }
        // Temporary local bypass: allow any username while backend login is disabled.
        boolean bypassLogin = true;
        if (bypassLogin) {
            _loginState.postValue(new LoginSuccessState());
            return;
        }
        _loginState.postValue(new LoginLoadingState());
        disposables.add(
                operatorRepo
                        .login(username, password)
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribeOn(Schedulers.io())
                        .subscribe(success -> {
                                    if (success) {
                                        _loginState.postValue(new LoginSuccessState());
                                    } else {
                                        _loginState.postValue(new LoginErrorState("Failed to save login data"));
                                    }
                                },
                                throwable ->
                                        _loginState.postValue(new LoginErrorState("Login Failed, " + throwable.getMessage()))

                        )

        );

    }

    @Override
    protected void onCleared() {
        super.onCleared();
        disposables.clear();
    }
}
