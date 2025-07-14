package egypt.mod.secure_scan.di;

import android.content.Context;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import javax.inject.Named;
import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import egypt.mod.secure_scan.data.datasource.remote.OkHttpManager;
import egypt.mod.secure_scan.data.datasource.remote.services.FetchVisitorDataService;
import egypt.mod.secure_scan.data.datasource.remote.services.LoginService;
import egypt.mod.secure_scan.data.datasource.remote.services.UpdateService;
import egypt.mod.secure_scan.data.datasource.remote.utils.FetchVisitorDataRetrofit;
import egypt.mod.secure_scan.data.datasource.remote.utils.LoginRetrofit;
import egypt.mod.secure_scan.data.datasource.remote.utils.UpdateRetrofit;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

@InstallIn(SingletonComponent.class)
@Module
public class ServicesModule {

    @Provides
    @Singleton
    @Named("httpClient")
    public OkHttpClient provideOkhttpClient(@ApplicationContext Context context) {
        return new OkHttpManager().getHttpInstance(context);
    }

    @Provides
    @Singleton
    @Named("httpsClient")
    public OkHttpClient provideOkhttpsClient(@ApplicationContext Context context) {
        return new OkHttpManager().getHttpsInstance(context);
    }


    @LoginRetrofit
    @Provides
    @Singleton
    public Retrofit provideLoginRetrofit(@Named("httpsClient") OkHttpClient okHttpClient) {
        Gson gson = new GsonBuilder()
                .setLenient()
                .create();

        return new Retrofit.Builder().baseUrl("https://10.50.8.86:30380")
                .client(okHttpClient).addConverterFactory(GsonConverterFactory.create(gson))
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create()).build();
    }

    @FetchVisitorDataRetrofit
    @Provides
    @Singleton
    public Retrofit provideFetchService(@Named("httpsClient") OkHttpClient okHttpClient) {
        return new Retrofit.Builder().baseUrl("https://10.50.8.86:30380")
                .client(okHttpClient).addConverterFactory(GsonConverterFactory.create())
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create()).build();
    }


    @UpdateRetrofit
    @Provides
    @Singleton
    public Retrofit provideUpdateRetrofit(@Named("httpsClient") OkHttpClient okHttpClient) {
        return new Retrofit.Builder().baseUrl("https://10.50.8.86:30380")
                .client(okHttpClient).addConverterFactory(GsonConverterFactory.create())
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create()).build();
    }


    @Provides
    @Singleton
    public LoginService provideLoginService(@LoginRetrofit Retrofit retrofit) {
        return retrofit.create(LoginService.class);
    }

    @Provides
    @Singleton
    public UpdateService ProvideUpdateService(@UpdateRetrofit Retrofit retrofit) {
        return retrofit.create(UpdateService.class);
    }

    @Provides
    @Singleton
    public FetchVisitorDataService provideFetchDataService(@FetchVisitorDataRetrofit Retrofit retrofit) {
        return retrofit.create(FetchVisitorDataService.class);
    }
}
