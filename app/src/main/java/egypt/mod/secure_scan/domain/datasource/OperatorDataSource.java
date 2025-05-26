package egypt.mod.secure_scan.domain.datasource;

import egypt.mod.secure_scan.domain.model.Operator;
import io.reactivex.Single;

public interface OperatorDataSource {
    Single<Long> login(Operator operator);
}
