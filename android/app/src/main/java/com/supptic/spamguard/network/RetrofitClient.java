package com.supptic.spamguard.network;

import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    private static final String SERVEUR_URL = "https://spamguard.sikapal.org/";
    private static final String LOCAL_URL = "http://10.53.239.159:8000/";
    private static String baseUrl = SERVEUR_URL;
    private static ApiService api;

    public static synchronized void setBaseUrl(String url) {
        baseUrl = url.endsWith("/") ? url : url + "/";
        api = null;
    }

    public static String getServeurUrl() { return SERVEUR_URL; }
    public static String getLocalUrl() { return LOCAL_URL; }

    public static synchronized ApiService getApi() {
        if (api == null) {
            OkHttpClient client = new OkHttpClient.Builder()
                    .connectTimeout(10, TimeUnit.SECONDS)
                    .readTimeout(10, TimeUnit.SECONDS)
                    .build();

            api = new Retrofit.Builder()
                    .baseUrl(baseUrl)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                    .create(ApiService.class);
        }
        return api;
    }
}
