package com.rnd.secure_scan.data.datasource.remote.impl;

import com.rnd.secure_scan.data.datasource.remote.datasource.LoginDataSource;
import com.rnd.secure_scan.data.datasource.remote.listeners.LoginListener;
import com.rnd.secure_scan.data.datasource.remote.services.LoginService;
import com.rnd.secure_scan.domain.model.LoginResponse;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;

public class LoginDataSourceImpl implements LoginDataSource {
    private final LoginService loginService;

    public LoginDataSourceImpl(LoginService loginService) {
        this.loginService = loginService;
    }

    @Override
    public Single<LoginResponse> login(String username, String password) {
        return Single.create(emitter -> loginService.login(username, password)
                .observeOn(Schedulers.io()).subscribeOn(Schedulers.io())
                .subscribe(new LoginListener(emitter)));
    }
}
