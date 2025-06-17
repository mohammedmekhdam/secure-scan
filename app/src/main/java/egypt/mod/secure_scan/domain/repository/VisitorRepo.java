package egypt.mod.secure_scan.domain.repository;

import egypt.mod.secure_scan.domain.model.UpdateVisitorDataResponse;
import egypt.mod.secure_scan.domain.model.Visitor;
import egypt.mod.secure_scan.domain.model.VisitorAction;
import io.reactivex.Single;

public interface VisitorRepo {
    Single<Visitor> fetchVisitorData(String visitorId);

    Single<UpdateVisitorDataResponse> updateVisitorData(VisitorAction action);
}
