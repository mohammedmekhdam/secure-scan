package com.rnd.secure_scan.utils;

import com.rnd.secure_scan.domain.model.Visitor;

public interface SharedPreferencesUtil {

    void setOperatorId(long operatorId);

    long getOperatorId();

    void setDefaultLocation(long locationId);

    long getDefaultLocation();

    Visitor getVisitorData();

    void setVisitorData(Visitor visitor);
}
