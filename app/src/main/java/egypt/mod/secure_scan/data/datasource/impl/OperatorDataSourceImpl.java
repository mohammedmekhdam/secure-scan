package egypt.mod.secure_scan.data.datasource.impl;

import egypt.mod.secure_scan.domain.datasource.OperatorDataSource;
import egypt.mod.secure_scan.domain.model.Operator;
import io.reactivex.Single;

public class OperatorDataSourceImpl implements OperatorDataSource {
    @Override
    public Single<Long> login(Operator operator) {
        return null;
    }
}
