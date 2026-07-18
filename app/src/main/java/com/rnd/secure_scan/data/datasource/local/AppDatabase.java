package com.rnd.secure_scan.data.datasource.local;


import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.rnd.secure_scan.data.datasource.local.db.dao.ActionDao;
import com.rnd.secure_scan.data.datasource.local.db.dao.LocationActionDao;
import com.rnd.secure_scan.data.datasource.local.db.dao.LocationDao;
import com.rnd.secure_scan.data.datasource.local.db.dao.OperatorDao;
import com.rnd.secure_scan.data.datasource.local.db.entity.Action;
import com.rnd.secure_scan.data.datasource.local.db.entity.Location;
import com.rnd.secure_scan.data.datasource.local.db.entity.LocationAction;
import com.rnd.secure_scan.data.datasource.local.db.entity.Operator;

@Database(
        entities = {Action.class, Location.class,
                LocationAction.class, Operator.class},
        version = 1)
public abstract class AppDatabase extends RoomDatabase {


    public abstract LocationDao locationDao();

    public abstract ActionDao actionDao();

    public abstract LocationActionDao locationActionDao();

    public abstract OperatorDao operatorDao();


}