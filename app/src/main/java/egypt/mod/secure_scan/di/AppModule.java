package egypt.mod.secure_scan.di;

import android.content.Context;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import egypt.mod.secure_scan.utils.HashUtils;
import egypt.mod.secure_scan.utils.SharedPreferencesUtil;
import egypt.mod.secure_scan.utils.SharedPreferencesUtilImpl;

@InstallIn(SingletonComponent.class)
@Module
public class AppModule {

    @Provides
    @Singleton
    public SharedPreferencesUtil ProvideSharedPreferencesUtil(
            @ApplicationContext Context context) {
        return new SharedPreferencesUtilImpl(context);
    }

    @Provides
    @Singleton
    public HashUtils provideHashUtils(){
        return new HashUtils();
    }
}
