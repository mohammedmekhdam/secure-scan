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
    private final ScanDataSource scanDataSource;
    private final UpdateDataSource updateDataSource;

    public VisitorRepoImpl(ScanDataSource scanDataSource, UpdateDataSource updateDataSource) {
        this.scanDataSource = scanDataSource;
        this.updateDataSource = updateDataSource;
    }

    @Override
    public Single<Visitor> fetchVisitorData(String visitorId) {
        if (visitorId == null || visitorId.trim().isEmpty()) {
            return Single.error(new IllegalArgumentException("Visitor ID must not be null or empty"));
        }

        long id;
        try {
            id = Long.parseLong(visitorId.trim());
        } catch (NumberFormatException e) {
            Log.e(TAG, "Invalid visitor ID format: " + visitorId, e);
            return Single.error(new IllegalArgumentException("Invalid visitor ID format", e));
        }

        FetchVisitorDataRequest request = new FetchVisitorDataRequest(id);
        return scanDataSource.fetchData(request)
                .flatMap(this::handleFetchResponse)
                .subscribeOn(Schedulers.io())
                .observeOn(Schedulers.io());

    }

    private Single<Visitor> handleFetchResponse(FetchVisitorDataResponse response) {
        if (response == null) {
            Log.w(TAG, "FetchVisitorDataResponse is null");
            return Single.error(new Exception("No response received from server"));
        }
        if (response.getRetCode() != 200) {
            Log.i(TAG, "Fetch failed with code: " + response.getRetCode());
            return Single.error(new Exception("Visitor not found or invalid response code: " + response.getRetCode()));
        }

        Visitor visitor = new Visitor();
        visitor.setName(response.getName());
        visitor.setPhoneNumber(String.valueOf(response.getPhoneNumber()));
        visitor.setRank(response.getRank());
        visitor.setNationality(response.getNationality());
        visitor.setImageUrl(response.getImageUrl());
        return Single.just(visitor);
    }

    @Override
    public Single<UpdateVisitorDataResponse> updateVisitorData(VisitorAction action) {
        if (action == null) {
            return Single.error(new IllegalArgumentException("VisitorAction must not be null"));
        }
        UpdateVisitorDataRequest request = new UpdateVisitorDataRequest(
                action.getUserId(),
                action.getVisitorId(),
                action.getLocationId(),
                action.getActionId()
        );
        return updateDataSource.updateData(request);

    }
}
