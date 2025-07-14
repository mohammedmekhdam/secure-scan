package egypt.mod.secure_scan.data.datasource.remote.impl;

import egypt.mod.secure_scan.data.datasource.remote.datasource.LoginDataSource;
import egypt.mod.secure_scan.data.datasource.remote.listeners.LoginListener;
import egypt.mod.secure_scan.data.datasource.remote.services.LoginService;
import egypt.mod.secure_scan.domain.model.LoginResponse;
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
