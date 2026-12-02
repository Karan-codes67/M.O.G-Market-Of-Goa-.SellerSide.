package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;
import java.util.List;

public class ViewOrdersActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private OrderAdapter adapter;
    private List<Order> orderList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_orders);

        db = FirebaseFirestore.getInstance();

        RecyclerView rv = findViewById(R.id.rvOrders);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new OrderAdapter(orderList);
        rv.setAdapter(adapter);

        findViewById(R.id.btnPopular).setOnClickListener(v ->
                loadOrders("quantity"));
        findViewById(R.id.btnByDate).setOnClickListener(v ->
                loadOrders("orderTime"));

        findViewById(R.id.btnMenu).setOnClickListener(v -> {
            startActivity(new Intent(this, DashboardActivity.class));
            finish();
        });

        loadOrders("orderTime"); // default sort
    }

    private void loadOrders(String sortField) {
        db.collection("orders")
                .orderBy(sortField, Query.Direction.DESCENDING)
                .get()
                .addOnSuccessListener(snapshots -> {
                    orderList.clear();
                    for (var doc : snapshots) {
                        Order o = doc.toObject(Order.class);
                        o.id = doc.getId();
                        orderList.add(o);
                    }
                    adapter.notifyDataSetChanged();
                });
    }
}