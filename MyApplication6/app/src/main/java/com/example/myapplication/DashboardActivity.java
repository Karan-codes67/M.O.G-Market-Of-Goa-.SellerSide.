package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class DashboardActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private FirebaseAuth auth;

    private TextView tvItemCount, tvOrderCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        tvItemCount = findViewById(R.id.tvItemCount);
        tvOrderCount = findViewById(R.id.tvOrderCount);

        Button btnAddRemove = findViewById(R.id.btnAddRemove);
        Button btnMyProducts = findViewById(R.id.btnMyProducts);
        Button btnViewOrders = findViewById(R.id.btnViewOrders);

        btnAddRemove.setOnClickListener(v ->
                startActivity(new Intent(this, AddProductActivity.class)));

        btnMyProducts.setOnClickListener(v ->
                startActivity(new Intent(this, MyProductsActivity.class)));

        btnViewOrders.setOnClickListener(v ->
                startActivity(new Intent(this, ViewOrdersActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCounts(); // refresh numbers every time user returns here
    }

    private void loadCounts() {
        db.collection("products")
                .get()
                .addOnSuccessListener(snapshot ->
                        tvItemCount.setText(String.valueOf(snapshot.size())))
                .addOnFailureListener(e ->
                        tvItemCount.setText("0"));

        db.collection("orders")
                .get()
                .addOnSuccessListener(snapshot ->
                        tvOrderCount.setText(String.valueOf(snapshot.size())))
                .addOnFailureListener(e ->
                        tvOrderCount.setText("0"));
    }

    // Optional: add a logout button in your layout and wire it here
    private void logout() {
        auth.signOut();
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}