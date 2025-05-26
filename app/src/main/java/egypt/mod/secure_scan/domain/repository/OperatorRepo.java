package egypt.mod.secure_scan.domain.repository;

import egypt.mod.secure_scan.domain.model.Operator;
import io.reactivex.Single;

public interface OperatorRepo {
    Single<Long> login(Operator operator);
}
