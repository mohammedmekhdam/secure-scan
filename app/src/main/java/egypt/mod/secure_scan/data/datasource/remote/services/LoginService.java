package egypt.mod.secure_scan.data.datasource.remote.services;

import egypt.mod.secure_scan.domain.model.LoginRequest;
import egypt.mod.secure_scan.domain.model.LoginResponse;
import io.reactivex.Single;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface LoginService {

    @POST("/login")
    Single<LoginResponse> login(@Body LoginRequest requestBody);
}
