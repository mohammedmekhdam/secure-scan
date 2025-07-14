package egypt.mod.secure_scan.data.datasource.remote.datasource;

import egypt.mod.secure_scan.domain.model.LoginRequest;
import egypt.mod.secure_scan.domain.model.LoginResponse;
import io.reactivex.Single;

public interface LoginDataSource {

    Single<LoginResponse> login(String username, String password);

}
