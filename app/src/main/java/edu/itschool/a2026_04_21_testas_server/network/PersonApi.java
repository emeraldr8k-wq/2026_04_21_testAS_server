package edu.itschool.a2026_04_21_testas_server.network;

import android.app.Person;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface PersonApi {
    @GET("person")
    Call<List<Person>> getAll();
    @DELETE("person/{id}")
    Call<Void> deleteById(@Path(value = "id") String id);







}
