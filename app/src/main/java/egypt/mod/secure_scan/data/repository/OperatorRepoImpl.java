package egypt.mod.secure_scan.data.repository;

import egypt.mod.secure_scan.domain.model.Operator;
import egypt.mod.secure_scan.domain.repository.OperatorRepo;
import io.reactivex.Single;

public class OperatorRepoImpl implements OperatorRepo {
    @Override
    public Single<Long> login(Operator operator) {
        return null;
    }
}
