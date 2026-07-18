package com.rnd.secure_scan.di;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import com.rnd.secure_scan.data.datasource.remote.datasource.LoginDataSource;
import com.rnd.secure_scan.data.datasource.remote.datasource.ScanDataSource;
import com.rnd.secure_scan.data.datasource.remote.datasource.UpdateDataSource;
import com.rnd.secure_scan.data.repository.LocationRepoImpl;
import com.rnd.secure_scan.data.repository.OperatorRepoImpl;
import com.rnd.secure_scan.data.repository.VisitorRepoImpl;
import com.rnd.secure_scan.domain.datasource.LocationDataSource;
import com.rnd.secure_scan.domain.datasource.OperatorDataSource;
import com.rnd.secure_scan.domain.repository.LocationRepo;
import com.rnd.secure_scan.domain.repository.OperatorRepo;
import com.rnd.secure_scan.domain.repository.VisitorRepo;
import com.rnd.secure_scan.utils.HashUtils;
import com.rnd.secure_scan.utils.SharedPreferencesUtil;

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
