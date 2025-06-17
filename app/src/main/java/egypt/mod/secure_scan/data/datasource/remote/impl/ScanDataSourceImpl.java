package egypt.mod.secure_scan.data.datasource.remote.impl;

import egypt.mod.secure_scan.data.datasource.remote.datasource.ScanDataSource;
import egypt.mod.secure_scan.data.datasource.remote.listeners.FetchDataListener;
import egypt.mod.secure_scan.data.datasource.remote.services.FetchVisitorDataService;
import egypt.mod.secure_scan.domain.model.FetchVisitorDataRequest;
import egypt.mod.secure_scan.domain.model.FetchVisitorDataResponse;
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
