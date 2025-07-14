package egypt.mod.secure_scan.data.datasource.remote.services;

import egypt.mod.secure_scan.domain.model.LoginResponse;
import io.reactivex.Single;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface LoginService {

    @GET("/ords/visitor_tracking/integration/login")
    Single<LoginResponse> login(
            @Query("username") String username,
            @Query("password") String password
    );
}
