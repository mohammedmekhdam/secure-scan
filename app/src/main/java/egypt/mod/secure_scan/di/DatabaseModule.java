package egypt.mod.secure_scan.di;

import android.content.Context;

import androidx.room.Room;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import egypt.mod.secure_scan.data.datasource.local.AppDatabase;
import egypt.mod.secure_scan.data.datasource.local.db.dao.ActionDao;
import egypt.mod.secure_scan.data.datasource.local.db.dao.LocationActionDao;
import egypt.mod.secure_scan.data.datasource.local.db.dao.LocationDao;
import egypt.mod.secure_scan.data.datasource.local.db.dao.OperatorDao;


@InstallIn(SingletonComponent.class)
@Module
public class DatabaseModule {
    private static final String DB_NAME = "Secure_scan_db";
    AppDatabase appDatabase;


    @Provides
    @Singleton
    public AppDatabase provideAppDatabase(@ApplicationContext Context context) {
        if (appDatabase != null) {
            return appDatabase;
        } else
            return Room.databaseBuilder(
                    context,
                    AppDatabase.class,
                    DB_NAME
            ).build();
    }

    @Provides
    public LocationDao provideLocationDao(AppDatabase appDatabase) {
        return appDatabase.locationDao();
    }

    @Provides
    public OperatorDao provideOperatorDao(AppDatabase appDatabase) {
        return appDatabase.operatorDao();
    }

    @Provides
    public ActionDao provideActionDao(AppDatabase appDatabase) {
        return appDatabase.actionDao();
    }

    @Provides
    public LocationActionDao provideLocationActionDao(AppDatabase appDatabase) {
        return appDatabase.locationActionDao();
    }
}
