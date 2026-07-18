package com.rnd.secure_scan.data.datasource.remote.listeners;

import com.rnd.secure_scan.domain.model.UpdateVisitorDataRequest;
import com.rnd.secure_scan.domain.model.UpdateVisitorDataResponse;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;

public class UpdateDataListener implements SingleObserver<UpdateVisitorDataResponse> {
    SingleEmitter<UpdateVisitorDataResponse> emitter;
    UpdateVisitorDataRequest request;

    public UpdateDataListener(SingleEmitter<UpdateVisitorDataResponse> emitter, UpdateVisitorDataRequest request) {
        this.emitter = emitter;
        this.request = request;
    }


    @Override
    public void onSubscribe(Disposable d) {

    }

    @Override
    public void onSuccess(UpdateVisitorDataResponse updateVisitorDataResponse) {
        emitter.onSuccess(updateVisitorDataResponse);
    }

    @Override
    public void onError(Throwable e) {
        emitter.onError(e);
    }
}

