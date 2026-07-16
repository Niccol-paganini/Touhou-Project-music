package com.touhou.gallery.network;

import android.content.Context;

import com.touhou.gallery.BuildConfig;
import com.touhou.gallery.util.SessionManager;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public final class ApiClient {
    private static volatile ApiService service;

    private ApiClient() {}

    public static ApiService get(Context context) {
        if (service == null) {
            synchronized (ApiClient.class) {
                if (service == null) {
                    Context appContext = context.getApplicationContext();
                    SessionManager session = new SessionManager(appContext);
                    HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
                    logging.setLevel(BuildConfig.DEBUG
                            ? HttpLoggingInterceptor.Level.BASIC
                            : HttpLoggingInterceptor.Level.NONE);

                    OkHttpClient client = new OkHttpClient.Builder()
                            .connectTimeout(10, TimeUnit.SECONDS)
                            .readTimeout(20, TimeUnit.SECONDS)
                            .addInterceptor(chain -> {
                                okhttp3.Request.Builder request = chain.request().newBuilder()
                                        .header("Accept", "application/json");
                                String token = session.getToken();
                                if (!token.isEmpty()) {
                                    request.header("Authorization", "Bearer " + token);
                                }
                                return chain.proceed(request.build());
                            })
                            .addInterceptor(logging)
                            .build();

                    service = new Retrofit.Builder()
                            .baseUrl(BuildConfig.API_BASE_URL)
                            .client(client)
                            .addConverterFactory(GsonConverterFactory.create())
                            .build()
                            .create(ApiService.class);
                }
            }
        }
        return service;
    }
}

