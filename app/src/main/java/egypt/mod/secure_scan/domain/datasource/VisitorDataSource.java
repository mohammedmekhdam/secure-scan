package egypt.mod.secure_scan.domain.datasource;

import android.database.Observable;

import egypt.mod.secure_scan.domain.model.Visitor;
import egypt.mod.secure_scan.domain.model.VisitorAction;

public interface VisitorDataSource {
    Observable<Visitor> fetchVisitorData(long visitorId);
    Observable<String> updateVisitorData(VisitorAction action);
}
