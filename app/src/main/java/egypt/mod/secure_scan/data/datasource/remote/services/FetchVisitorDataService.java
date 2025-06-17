package egypt.mod.secure_scan.data.datasource.remote.services;

import egypt.mod.secure_scan.domain.model.FetchVisitorDataResponse;
import io.reactivex.Single;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface FetchVisitorDataService {
    @GET("/ords/visitor_tracking/integration/user_details")
    Single<FetchVisitorDataResponse> fetchVisitorData(@Query("id") Long visitorId);
}
