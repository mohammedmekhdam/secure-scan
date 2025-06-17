package egypt.mod.secure_scan.data.datasource.remote.impl;

import egypt.mod.secure_scan.data.datasource.remote.datasource.LoginDataSource;
import egypt.mod.secure_scan.data.datasource.remote.listeners.LoginListener;
import egypt.mod.secure_scan.data.datasource.remote.services.LoginService;
import egypt.mod.secure_scan.domain.model.LoginRequest;
import egypt.mod.secure_scan.domain.model.LoginResponse;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;

public class LoginDataSourceImpl implements LoginDataSource {
    private final LoginService loginService;

    public LoginDataSourceImpl(LoginService loginService) {
        this.loginService = loginService;
    }

    @Override
    public Single<LoginResponse> login(LoginRequest request) {
        return Single.create(emitter -> loginService.login(request)
                .observeOn(Schedulers.io()).subscribeOn(Schedulers.io())
                .subscribe(new LoginListener(emitter, request)));
    }
}
