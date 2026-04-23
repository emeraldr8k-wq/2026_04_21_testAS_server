package edu.itschool.a2026_04_21_testas_server.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;

import java.util.ArrayList;
import java.util.List;

import edu.itschool.a2026_04_21_testas_server.databinding.ItemPersonBinding;
import edu.itschool.a2026_04_21_testas_server.dto.Person;
import edu.itschool.a2026_04_21_testas_server.network.RetrofitFactory;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PersonAdapter extends Adapter<PersonAdapter.ViewHolder> {
    private final List<Person> data = new ArrayList<>();

    public void update(List<Person> newData){
        data.clear();
        data.addAll(newData);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(
                ItemPersonBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent,
                        false
                )


        );
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(data.get(position));

    }



    @Override
    public int getItemCount() {
        return 0;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemPersonBinding binding;

        public ViewHolder(ItemPersonBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bing(Person person) {
            binding.tvName.setText(person.getName() + " " + person.getEmail());
            binding.getRoot().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    RetrofitFactory.getINSTANCE()
                            .getPersonApi()
                            .deleteById(person.getId()).enqueue(new Callback<Void>() {
                                @Override
                                public void onResponse(Call<Void> call, Response<Void> response) {
                                    if (response.code() == 200) {
                                        for (Person datum : data) {
                                            if (datum.getId().equals(person.getId()))
                                                data.remove(datum);
                                        }
                                        notifyDataSetChanged();
                                    }
                                }

                                @Override
                                public void onFailure(Call<Void> call, Throwable t) {

                                }
                            });
                }
            });
        }
    }
}