package com.rnd.secure_scan.domain.repository;

import com.rnd.secure_scan.domain.model.UpdateVisitorDataResponse;
import com.rnd.secure_scan.domain.model.Visitor;
import com.rnd.secure_scan.domain.model.VisitorAction;
import io.reactivex.Single;

public interface VisitorRepo {
    Single<Visitor> fetchVisitorData(String visitorId);

    Single<UpdateVisitorDataResponse> updateVisitorData(VisitorAction action);
}
