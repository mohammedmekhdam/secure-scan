package com.rnd.secure_scan.data.datasource.impl;

import com.rnd.secure_scan.data.datasource.local.db.dao.OperatorDao;
import com.rnd.secure_scan.data.datasource.local.db.entity.Operator;
import com.rnd.secure_scan.domain.datasource.OperatorDataSource;
import io.reactivex.Completable;

public class OperatorDataSourceImpl implements OperatorDataSource {

    OperatorDao operatorDao;

    public OperatorDataSourceImpl(OperatorDao operatorDao) {
        this.operatorDao = operatorDao;
    }


    public Completable insertOperator(Operator operator) {
        return operatorDao.deleteAll()
                .andThen(operatorDao.insertOperator(operator));
    }

}
