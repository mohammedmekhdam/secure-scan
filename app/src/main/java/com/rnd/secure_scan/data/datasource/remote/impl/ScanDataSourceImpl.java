package com.rnd.secure_scan.data.datasource.remote.impl;

import com.rnd.secure_scan.data.datasource.remote.datasource.ScanDataSource;
import com.rnd.secure_scan.data.datasource.remote.listeners.FetchDataListener;
import com.rnd.secure_scan.data.datasource.remote.services.FetchVisitorDataService;
import com.rnd.secure_scan.domain.model.FetchVisitorDataRequest;
import com.rnd.secure_scan.domain.model.FetchVisitorDataResponse;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;

public class ScanDataSourceImpl implements ScanDataSource {

    private final FetchVisitorDataService service;

    public ScanDataSourceImpl(FetchVisitorDataService service) {
        this.service = service;
    }

    @Override
    public Single<FetchVisitorDataResponse> fetchData(FetchVisitorDataRequest request) {
        return Single.create(emitter -> service.fetchVisitorData(request.getVisitorId())
                .observeOn(Schedulers.io())
                .subscribeOn(Schedulers.io())
                .subscribe(new FetchDataListener(emitter, request)));
    }
}
