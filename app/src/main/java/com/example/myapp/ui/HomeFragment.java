package com.example.myapp.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.myapp.R;
import com.example.myapp.model.Item;
import com.example.myapp.network.ApiClient;
import com.example.myapp.network.ApiService;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeFragment extends Fragment {
    private RecyclerView recycler;
    private ProgressBar progressBar;
    private SwipeRefreshLayout swipeRefresh;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle s) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        recycler = view.findViewById(R.id.recycler);
        progressBar = view.findViewById(R.id.progressBar);
        swipeRefresh = view.findViewById(R.id.swipeRefresh);

        int span = getResources().getConfiguration().screenWidthDp >= 600 ? 2 : 1;
        recycler.setLayoutManager(new GridLayoutManager(requireContext(), span));

        swipeRefresh.setOnRefreshListener(this::fetchItems);
        fetchItems();
        return view;
    }

    private void fetchItems() {
        if (!swipeRefresh.isRefreshing()) progressBar.setVisibility(View.VISIBLE);

        ApiService api = ApiClient.getClient().create(ApiService.class);
        api.getItems().enqueue(new Callback<List<Item>>() {
            @Override public void onResponse(@NonNull Call<List<Item>> call, @NonNull Response<List<Item>> response) {
                progressBar.setVisibility(View.GONE);
                if (swipeRefresh.isRefreshing()) swipeRefresh.setRefreshing(false);
                if (response.isSuccessful() && response.body() != null) {
                    recycler.setAdapter(new ItemAdapter(response.body()));
                } else {
                    String error = "API Error";
                    try { if (response.errorBody() != null) error = response.errorBody().string(); } catch (IOException e) { e.printStackTrace();}
                    Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
                }
            }

            @Override public void onFailure(@NonNull Call<List<Item>> call, @NonNull Throwable t) {
                progressBar.setVisibility(View.GONE);
                if (swipeRefresh.isRefreshing()) swipeRefresh.setRefreshing(false);
                Toast.makeText(requireContext(), "Network Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
