package egypt.mod.secure_scan.data.datasource.impl;

import android.database.Observable;

import egypt.mod.secure_scan.domain.datasource.VisitorDataSource;
import egypt.mod.secure_scan.domain.model.Visitor;
import egypt.mod.secure_scan.domain.model.VisitorAction;

public class VisitorDataSourceImpl implements VisitorDataSource {
    @Override
    public Observable<Visitor> fetchVisitorData(long visitorId) {
        return null;
    }

    @Override
    public Observable<String> updateVisitorData(VisitorAction action) {
        return null;
    }
}
