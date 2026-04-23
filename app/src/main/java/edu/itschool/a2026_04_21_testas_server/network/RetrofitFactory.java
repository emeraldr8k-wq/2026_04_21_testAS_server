package edu.itschool.a2026_04_21_testas_server.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitFactory {
    private static RetrofitFactory INSTANCE;
    private final Retrofit retrofit = new Retrofit.Builder()
            .baseUrl("http://192.168.1.140:8081/")
            .addConverterFactory(GsonConverterFactory.create())
            .build();

    private RetrofitFactory() {
    }

    public static synchronized RetrofitFactory getINSTANCE() {
        if (INSTANCE == null) {
            INSTANCE = new RetrofitFactory();
        }
        return INSTANCE;
    }


    public PersonApi getPersonApi() {
        return retrofit.create(PersonApi.class);
    }
}
