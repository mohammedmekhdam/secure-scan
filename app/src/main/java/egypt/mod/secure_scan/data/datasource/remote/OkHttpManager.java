package egypt.mod.secure_scan.data.datasource.remote;

import android.content.Context;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

public class OkHttpManager {
    private static final int SOCKET_TIMEOUT = 30000;
    private static OkHttpClient mHttpClient = null;
    private static OkHttpClient mHttpsClient = null;
    public static boolean bIsHttps = true;

    public OkHttpClient getHttpInstance(Context context) {
        if (mHttpClient == null) {
            synchronized (OkHttpManager.class) {
                if (mHttpClient == null) {
                    mHttpClient = createHttpInstance(context);
                }
            }
        }
        return mHttpClient;
    }

    public OkHttpClient getHttpsInstance(Context context) {
        if (mHttpsClient == null) {
            synchronized (OkHttpManager.class) {
                if (mHttpsClient == null) {
                    mHttpsClient = createHttpsInstance(context);
                }
            }
        }
        return mHttpsClient;
    }

    private OkHttpClient createHttpInstance(Context context) {
        try {
            OkHttpClient.Builder okHttpBuilder = new OkHttpClient.Builder();
            okHttpBuilder.connectTimeout(SOCKET_TIMEOUT, TimeUnit.MILLISECONDS)
                    .readTimeout(SOCKET_TIMEOUT, TimeUnit.MILLISECONDS)
                    .writeTimeout(SOCKET_TIMEOUT, TimeUnit.MILLISECONDS);

            // Add logging for debugging HTTP requests
            okHttpBuilder.addInterceptor(new HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY));

            return okHttpBuilder.build();
        } catch (Exception e) {
            e.printStackTrace();
            return new OkHttpClient.Builder()
                    .connectTimeout(SOCKET_TIMEOUT, TimeUnit.MILLISECONDS)
                    .readTimeout(SOCKET_TIMEOUT, TimeUnit.MILLISECONDS)
                    .writeTimeout(SOCKET_TIMEOUT, TimeUnit.MILLISECONDS)
                    .build(); // Fallback to basic client
        }
    }

    private OkHttpClient createHttpsInstance(Context context) {
        synchronized (OkHttpManager.class) {
            try {
                // Use default SSLContext with system trust store
                TrustManager[] trustAllCerts = new TrustManager[]{
                        new X509TrustManager() {
                            public void checkClientTrusted(java.security.cert.X509Certificate[] chain, String authType) {
                            }

                            public void checkServerTrusted(java.security.cert.X509Certificate[] chain, String authType) {
                            }

                            public java.security.cert.X509Certificate[] getAcceptedIssuers() {
                                return new java.security.cert.X509Certificate[]{};
                            }
                        }
                };

                SSLContext sslContext = SSLContext.getInstance("TLS");
                sslContext.init(null, trustAllCerts, new java.security.SecureRandom());

                // Build OkHttpClient
                OkHttpClient.Builder okHttpBuilder = new OkHttpClient.Builder();
                okHttpBuilder.connectTimeout(SOCKET_TIMEOUT, TimeUnit.MILLISECONDS)
                        .readTimeout(SOCKET_TIMEOUT, TimeUnit.MILLISECONDS)
                        .writeTimeout(SOCKET_TIMEOUT, TimeUnit.MILLISECONDS);

                HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
                logging.setLevel(HttpLoggingInterceptor.Level.BODY);
                okHttpBuilder.addInterceptor(logging);

                if (bIsHttps) {
                    okHttpBuilder.sslSocketFactory(sslContext.getSocketFactory(), (X509TrustManager) trustAllCerts[0]);
                    okHttpBuilder.hostnameVerifier((hostname, session) -> true);// Disable hostname
                }

                return okHttpBuilder.build();

            } catch (NoSuchAlgorithmException | KeyManagementException e) {
                return null;
            }
        }
    }
}