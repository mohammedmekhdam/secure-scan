package com.rnd.secure_scan.data.datasource.remote.listeners;

import com.rnd.secure_scan.domain.model.FetchVisitorDataRequest;
import com.rnd.secure_scan.domain.model.FetchVisitorDataResponse;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;

public class FetchDataListener implements SingleObserver<FetchVisitorDataResponse> {

    SingleEmitter<FetchVisitorDataResponse> emitter;
    FetchVisitorDataRequest request;

    public FetchDataListener(SingleEmitter<FetchVisitorDataResponse> emitter, FetchVisitorDataRequest request) {
        this.emitter = emitter;
        this.request = request;
    }

    @Override
    public void onSubscribe(Disposable d) {

    }

    @Override
    public void onSuccess(FetchVisitorDataResponse response) {
        emitter.onSuccess(response);
    }

    @Override
    public void onError(Throwable e) {
        emitter.onError(e);
    }
}
