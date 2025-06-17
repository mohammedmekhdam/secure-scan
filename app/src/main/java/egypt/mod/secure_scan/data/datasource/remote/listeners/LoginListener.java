package egypt.mod.secure_scan.data.datasource.remote.listeners;

import egypt.mod.secure_scan.domain.model.LoginRequest;
import egypt.mod.secure_scan.domain.model.LoginResponse;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;

public class LoginListener implements SingleObserver<LoginResponse> {

    SingleEmitter<LoginResponse> emitter;
    LoginRequest request;

    public LoginListener(SingleEmitter<LoginResponse> emitter, LoginRequest request) {
        this.emitter = emitter;
        this.request = request;
    }

    @Override
    public void onSubscribe(Disposable d) {

    }

    @Override
    public void onSuccess(LoginResponse loginResponse) {
        emitter.onSuccess(loginResponse);
    }

    @Override
    public void onError(Throwable e) {
        emitter.onError(e);
    }
}
