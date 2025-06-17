package egypt.mod.secure_scan.data.datasource.remote.impl;

import egypt.mod.secure_scan.data.datasource.remote.datasource.UpdateDataSource;
import egypt.mod.secure_scan.data.datasource.remote.listeners.UpdateDataListener;
import egypt.mod.secure_scan.data.datasource.remote.services.UpdateService;
import egypt.mod.secure_scan.domain.model.UpdateVisitorDataRequest;
import egypt.mod.secure_scan.domain.model.UpdateVisitorDataResponse;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;

public class UpdateDataSourceImpl implements UpdateDataSource {

    private final UpdateService service;

    public UpdateDataSourceImpl(UpdateService service) {
        this.service = service;
    }

    @Override
    public Single<UpdateVisitorDataResponse> updateData(UpdateVisitorDataRequest request) {
        return Single.create(emitter -> service.updateVisitorData(request)
                .observeOn(Schedulers.io())
                .subscribeOn(Schedulers.io())
                .subscribe(new UpdateDataListener(emitter, request)));
    }
}
