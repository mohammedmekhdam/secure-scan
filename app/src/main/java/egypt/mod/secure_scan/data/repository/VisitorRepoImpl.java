package egypt.mod.secure_scan.data.repository;

import android.util.Log;

import egypt.mod.secure_scan.data.datasource.remote.datasource.ScanDataSource;
import egypt.mod.secure_scan.data.datasource.remote.datasource.UpdateDataSource;
import egypt.mod.secure_scan.domain.model.FetchVisitorDataRequest;
import egypt.mod.secure_scan.domain.model.FetchVisitorDataResponse;
import egypt.mod.secure_scan.domain.model.UpdateVisitorDataRequest;
import egypt.mod.secure_scan.domain.model.UpdateVisitorDataResponse;
import egypt.mod.secure_scan.domain.model.Visitor;
import egypt.mod.secure_scan.domain.model.VisitorAction;
import egypt.mod.secure_scan.domain.repository.VisitorRepo;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;

public class VisitorRepoImpl implements VisitorRepo {
    private final String TAG = "VisitorRepoImpl";
    private ScanDataSource scanDataSource;
    private UpdateDataSource updateDataSource;

    public VisitorRepoImpl(ScanDataSource scanDataSource, UpdateDataSource updateDataSource) {
        this.scanDataSource = scanDataSource;
        this.updateDataSource = updateDataSource;
    }

    @Override
    public Single<Visitor> fetchVisitorData(String visitorId) {
        Long id;
        try {
            id = Long.parseLong(visitorId);
        } catch (NumberFormatException e) {
            return Single.error(new IllegalArgumentException("Invalid visitor ID format"));
        }

        FetchVisitorDataRequest request = new FetchVisitorDataRequest(id);
        return scanDataSource.fetchData(request)
                .flatMap(this::handleFetchResponse)
                .subscribeOn(Schedulers.io())
                .observeOn(Schedulers.io());

    }

    private Single<Visitor> handleFetchResponse(FetchVisitorDataResponse response) {
        if (response != null && response.getRetCode() == 200) {
            Visitor visitor = new Visitor();
            visitor.setName(response.getName());
            visitor.setPhoneNumber(String.valueOf(response.getPhoneNumber()));
            visitor.setRank(response.getRank());
            visitor.setNationality(response.getNationality());
            visitor.setImageUrl(response.getImageUrl());
            return Single.just(visitor);
        } else {
            Log.i(TAG, "Invalid response or visitor not found");
            return Single.error(new Exception("Invalid response or visitor not found"));
        }
    }

    @Override
    public Single<UpdateVisitorDataResponse> updateVisitorData(VisitorAction action) {
        UpdateVisitorDataRequest request = new UpdateVisitorDataRequest(action.getUserId(), action.getVisitorId(),
                action.getLocationId(), action.getActionId());
        return updateDataSource.updateData(request);
    }
}
