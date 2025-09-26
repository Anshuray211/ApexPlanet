package com.example.myapp.network;

import com.example.myapp.model.Item;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("/photos") // example endpoint; adjust to your backend
    Call<List<Item>> getItems();
}


