package com.rnd.secure_scan.data.datasource.remote.datasource;

import com.rnd.secure_scan.domain.model.LoginRequest;
import com.rnd.secure_scan.domain.model.LoginResponse;
import io.reactivex.Single;

public interface LoginDataSource {

    Single<LoginResponse> login(String username, String password);

}
