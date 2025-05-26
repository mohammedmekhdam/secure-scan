package egypt.mod.secure_scan.data.datasource.remote.services;


import android.content.Context;

import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;


import okhttp3.OkHttpClient;

public class OkHttpManager {

    private static final int SOCKET_TIMEOUT = 30000;

    private OkHttpClient mOkhttpClient = null;

    public static boolean bIsHttps = true;

    public OkHttpClient getInstance(Context context) {
        if (mOkhttpClient == null) {
            mOkhttpClient = createInstance(context);
        }
        return mOkhttpClient;
    }




    private OkHttpClient createInstance(Context context) {
        synchronized (OkHttpManager.class) {
            try {
                // Use default SSLContext with system trust store
                SSLContext sslContext = SSLContext.getInstance("TLS");
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null); // Use system trust store
                sslContext.init(null, trustManagerFactory.getTrustManagers(), null);

                // Build OkHttpClient
                OkHttpClient.Builder okHttpBuilder = new OkHttpClient.Builder();
                okHttpBuilder.connectTimeout(SOCKET_TIMEOUT, TimeUnit.MILLISECONDS)
                        .readTimeout(SOCKET_TIMEOUT, TimeUnit.MILLISECONDS)
                        .writeTimeout(SOCKET_TIMEOUT, TimeUnit.MILLISECONDS);

                if (bIsHttps) {
                    okHttpBuilder.sslSocketFactory(sslContext.getSocketFactory(), (X509TrustManager) trustManagerFactory.getTrustManagers()[0]);
                }

                return okHttpBuilder.build();

            } catch (NoSuchAlgorithmException | KeyManagementException e) {
                return null;
            } catch (KeyStoreException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

}

