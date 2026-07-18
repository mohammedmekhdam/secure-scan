package com.rnd.secure_scan.di;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import com.rnd.secure_scan.data.datasource.impl.LocationDataSourceImpl;
import com.rnd.secure_scan.data.datasource.impl.OperatorDataSourceImpl;
import com.rnd.secure_scan.data.datasource.local.db.dao.ActionDao;
import com.rnd.secure_scan.data.datasource.local.db.dao.LocationActionDao;
import com.rnd.secure_scan.data.datasource.local.db.dao.LocationDao;
import com.rnd.secure_scan.data.datasource.local.db.dao.OperatorDao;
import com.rnd.secure_scan.data.datasource.remote.datasource.LoginDataSource;
import com.rnd.secure_scan.data.datasource.remote.datasource.ScanDataSource;
import com.rnd.secure_scan.data.datasource.remote.datasource.UpdateDataSource;
import com.rnd.secure_scan.data.datasource.remote.impl.LoginDataSourceImpl;
import com.rnd.secure_scan.data.datasource.remote.impl.ScanDataSourceImpl;
import com.rnd.secure_scan.data.datasource.remote.impl.UpdateDataSourceImpl;
import com.rnd.secure_scan.data.datasource.remote.services.FetchVisitorDataService;
import com.rnd.secure_scan.data.datasource.remote.services.LoginService;
import com.rnd.secure_scan.data.datasource.remote.services.UpdateService;
import com.rnd.secure_scan.domain.datasource.LocationDataSource;
import com.rnd.secure_scan.domain.datasource.OperatorDataSource;

@InstallIn(SingletonComponent.class)
@Module
public class DatasourceModule {
    @Provides
    public LocationDataSource provideLocationDataSource(ActionDao actionDao, LocationDao locationDao,
                                                        LocationActionDao locationActionDao) {
        return new LocationDataSourceImpl(actionDao, locationDao, locationActionDao);
    }

    @Provides
    public OperatorDataSource provideOperatorDataSource(OperatorDao operatorDao) {
        return new OperatorDataSourceImpl(operatorDao);
    }

    @Provides
    public LoginDataSource provideLoginDataSource(LoginService loginService) {
        return new LoginDataSourceImpl(loginService);
    }

    @Provides
    public ScanDataSource provideScanDataSource(FetchVisitorDataService service) {
        return new ScanDataSourceImpl(service);
    }

    @Provides
    public UpdateDataSource ProvideUpdateDataSource(UpdateService service) {
        return new UpdateDataSourceImpl(service);
    }


}
