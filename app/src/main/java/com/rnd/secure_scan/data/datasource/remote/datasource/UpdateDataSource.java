package com.rnd.secure_scan.data.datasource.remote.datasource;

import com.rnd.secure_scan.domain.model.UpdateVisitorDataRequest;
import com.rnd.secure_scan.domain.model.UpdateVisitorDataResponse;
import io.reactivex.Single;

public interface UpdateDataSource {

    Single<UpdateVisitorDataResponse> updateData(UpdateVisitorDataRequest request);
}
