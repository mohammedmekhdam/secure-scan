package egypt.mod.secure_scan.di;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import egypt.mod.secure_scan.data.datasource.remote.datasource.LoginDataSource;
import egypt.mod.secure_scan.data.datasource.remote.datasource.ScanDataSource;
import egypt.mod.secure_scan.data.datasource.remote.datasource.UpdateDataSource;
import egypt.mod.secure_scan.data.repository.LocationRepoImpl;
import egypt.mod.secure_scan.data.repository.OperatorRepoImpl;
import egypt.mod.secure_scan.data.repository.VisitorRepoImpl;
import egypt.mod.secure_scan.domain.datasource.LocationDataSource;
import egypt.mod.secure_scan.domain.datasource.OperatorDataSource;
import egypt.mod.secure_scan.domain.repository.LocationRepo;
import egypt.mod.secure_scan.domain.repository.OperatorRepo;
import egypt.mod.secure_scan.domain.repository.VisitorRepo;
import egypt.mod.secure_scan.utils.HashUtils;
import egypt.mod.secure_scan.utils.SharedPreferencesUtil;

@InstallIn(SingletonComponent.class)
@Module
public class ReposModule {

    @Provides
    @Singleton
    public OperatorRepo provideOperatorRepo(OperatorDataSource operatorDataSource,
                                            LocationDataSource locationDataSource,
                                            LoginDataSource loginDataSource,
                                            SharedPreferencesUtil sharedPrefs,
                                            HashUtils hashUtils) {
        return new OperatorRepoImpl(operatorDataSource, locationDataSource, loginDataSource,
                sharedPrefs, hashUtils);
    }

    @Provides
    @Singleton
    public LocationRepo provideLocationRepo(LocationDataSource locationDataSource) {
        return new LocationRepoImpl(locationDataSource);
    }

    @Provides
    @Singleton
    public VisitorRepo provideVisitorRepo(ScanDataSource scanDataSource, UpdateDataSource updateDataSource) {
        return new VisitorRepoImpl(scanDataSource, updateDataSource);
    }
}
