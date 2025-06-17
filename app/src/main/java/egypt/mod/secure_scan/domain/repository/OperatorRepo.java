package egypt.mod.secure_scan.domain.repository;

import io.reactivex.Single;

public interface OperatorRepo {
    Single<Boolean> login(String username, String password);
}
