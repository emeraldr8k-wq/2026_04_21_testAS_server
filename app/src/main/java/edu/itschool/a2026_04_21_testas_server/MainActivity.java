package edu.itschool.a2026_04_21_testas_server;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import edu.itschool.a2026_04_21_testas_server.databinding.ActivityMainBinding;
import edu.itschool.a2026_04_21_testas_server.dto.Person;
import edu.itschool.a2026_04_21_testas_server.network.RetrofitFactory;
import edu.itschool.a2026_04_21_testas_server.ui.PersonAdapter;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;



public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        PersonAdapter personAdepter = new PersonAdapter();
        binding.rvPerson.setAdapter(personAdepter);


        RetrofitFactory.getINSTANCE().getPersonApi().getAll().enqueue(new Callback<List<Person>>() {
            @Override
            public void onResponse(Call<List<Person>> call, Response<List<Person>> response) {
                Log.i("MainActivity", response.body().toString());
                personAdepter.update(response.body());
            }

            @Override
            public void onFailure(Call<List<Person>> call, Throwable t) {
                Log.e("MainActivity", t.getMessage());
            }
        });

    }
}