package com.rnd.secure_scan.data.datasource.remote.datasource;

import com.rnd.secure_scan.domain.model.FetchVisitorDataRequest;
import com.rnd.secure_scan.domain.model.FetchVisitorDataResponse;
import io.reactivex.Single;

public interface ScanDataSource {

    Single<FetchVisitorDataResponse> fetchData(FetchVisitorDataRequest request);
}
