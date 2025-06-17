package egypt.mod.secure_scan.domain.datasource;

import egypt.mod.secure_scan.data.datasource.local.db.entity.Operator;
import io.reactivex.Completable;

public interface OperatorDataSource {

    Completable insertOperator(Operator operator);
}
