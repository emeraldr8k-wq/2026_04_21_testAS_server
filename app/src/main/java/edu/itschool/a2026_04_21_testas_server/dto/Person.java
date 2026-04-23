package edu.itschool.a2026_04_21_testas_server.dto;

import androidx.annotation.Nullable;

import com.google.gson.annotations.SerializedName;

public class Person {
    @Nullable
    @SerializedName("id")
    private String id;

    @Nullable
    @SerializedName("name")
    private String name;

    @Nullable
    @SerializedName("email")
    private String email;

    public Person() {
    }

    public Person(@Nullable String id, @Nullable String name, @Nullable String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    @Nullable
    public String getId() {
        return id;
    }

    @Nullable
    public String getName() {
        return name;
    }

    @Nullable
    public String getEmail() {
        return email;
    }


    public void setId(@Nullable String id) {
        this.id = id;
    }

    public void setName(@Nullable String name) {
        this.name = name;
    }

    public void setEmail(@Nullable String email) {
        this.email = email;
    }


    @Override
    public String toString() {
        return "PersonDto{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
