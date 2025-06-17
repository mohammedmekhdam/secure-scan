package egypt.mod.secure_scan.di;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import egypt.mod.secure_scan.data.datasource.impl.LocationDataSourceImpl;
import egypt.mod.secure_scan.data.datasource.impl.OperatorDataSourceImpl;
import egypt.mod.secure_scan.data.datasource.local.db.dao.ActionDao;
import egypt.mod.secure_scan.data.datasource.local.db.dao.LocationActionDao;
import egypt.mod.secure_scan.data.datasource.local.db.dao.LocationDao;
import egypt.mod.secure_scan.data.datasource.local.db.dao.OperatorDao;
import egypt.mod.secure_scan.data.datasource.remote.datasource.LoginDataSource;
import egypt.mod.secure_scan.data.datasource.remote.datasource.ScanDataSource;
import egypt.mod.secure_scan.data.datasource.remote.datasource.UpdateDataSource;
import egypt.mod.secure_scan.data.datasource.remote.impl.LoginDataSourceImpl;
import egypt.mod.secure_scan.data.datasource.remote.impl.ScanDataSourceImpl;
import egypt.mod.secure_scan.data.datasource.remote.impl.UpdateDataSourceImpl;
import egypt.mod.secure_scan.data.datasource.remote.services.FetchVisitorDataService;
import egypt.mod.secure_scan.data.datasource.remote.services.LoginService;
import egypt.mod.secure_scan.data.datasource.remote.services.UpdateService;
import egypt.mod.secure_scan.domain.datasource.LocationDataSource;
import egypt.mod.secure_scan.domain.datasource.OperatorDataSource;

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
