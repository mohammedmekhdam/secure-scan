package com.rnd.secure_scan.data.datasource.remote.services;

import com.rnd.secure_scan.domain.model.UpdateVisitorDataRequest;
import com.rnd.secure_scan.domain.model.UpdateVisitorDataResponse;
import io.reactivex.Single;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface UpdateService {
    @POST("/ords/visitor_tracking/integration/Update")
    Single<UpdateVisitorDataResponse> updateVisitorData(@Body UpdateVisitorDataRequest requestBody);
}
