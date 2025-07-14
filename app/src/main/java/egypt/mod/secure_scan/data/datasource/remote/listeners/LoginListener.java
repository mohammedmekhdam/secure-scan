package egypt.mod.secure_scan.data.datasource.remote.listeners;

import egypt.mod.secure_scan.domain.model.LoginResponse;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;

public class LoginListener implements SingleObserver<LoginResponse> {

    SingleEmitter<LoginResponse> emitter;


    public LoginListener(SingleEmitter<LoginResponse> emitter) {
        this.emitter = emitter;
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
