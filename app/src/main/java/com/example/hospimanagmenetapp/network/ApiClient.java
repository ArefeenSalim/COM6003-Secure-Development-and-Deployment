package com.example.hospimanagmenetapp.network;

import android.content.Context;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import java.util.concurrent.TimeUnit;

public class ApiClient {

    private final AppointmentApi appointmentApi;

    public ApiClient(Context ctx) {
        HttpLoggingInterceptor log = new HttpLoggingInterceptor();
        log.setLevel(HttpLoggingInterceptor.Level.BODY);

        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(15, TimeUnit.SECONDS)
                .writeTimeout(15, TimeUnit.SECONDS)
                .addInterceptor(new MockInterceptor(ctx))  // Mocked for Lab 2
                .addInterceptor(log)                       // Detailed logging for debugging
                .build();

        Gson gson = new GsonBuilder().setLenient().create();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://mock.hms.local/") // dummy; intercepted
                .addConverterFactory(GsonConverterFactory.create(gson))
                .client(client)
                .build();

        appointmentApi = retrofit.create(AppointmentApi.class);
    }

    public AppointmentApi appointmentApi() {
        return appointmentApi;
    }
}