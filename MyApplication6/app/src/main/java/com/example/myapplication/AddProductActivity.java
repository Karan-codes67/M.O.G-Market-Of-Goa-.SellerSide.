package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

public class AddProductActivity extends AppCompatActivity {

    private FirebaseFirestore db;

    private EditText etFoodName, etPrice, etAddress;
    private Spinner spProductType;
    private CheckBox cbAvailable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        db = FirebaseFirestore.getInstance();

        etFoodName = findViewById(R.id.etFoodName);
        etPrice = findViewById(R.id.etPrice);
        etAddress = findViewById(R.id.etAddress);
        spProductType = findViewById(R.id.spProductType);
        cbAvailable = findViewById(R.id.cbAvailable);

        // Populate the product type dropdown
        String[] types = {"Veg", "Non-Veg", "Beverage", "Dessert"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, types);
        spProductType.setAdapter(adapter);

        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnRemove = findViewById(R.id.btnRemove);
        ImageButton btnHome = findViewById(R.id.btnHome);

        btnAdd.setOnClickListener(v -> addProduct());
        btnRemove.setOnClickListener(v -> removeProduct());

        btnHome.setOnClickListener(v -> {
            startActivity(new Intent(this, DashboardActivity.class));
            finish();
        });
    }

    private void addProduct() {
        String name = etFoodName.getText().toString().trim();
        String type = spProductType.getSelectedItem().toString();
        String priceText = etPrice.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        boolean available = cbAvailable.isChecked();

        if (name.isEmpty() || priceText.isEmpty() || address.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid price", Toast.LENGTH_SHORT).show();
            return;
        }

        Product product = new Product(name, type, price, address, available);

        db.collection("products")
                .add(product)
                .addOnSuccessListener(docRef -> {
                    Toast.makeText(this, "Product added", Toast.LENGTH_SHORT).show();
                    clearFields();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error: " + e.getMessage(),
                                Toast.LENGTH_LONG).show());
    }

    private void removeProduct() {
        String name = etFoodName.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Enter the food name to remove", Toast.LENGTH_SHORT).show();
            return;
        }

        db.collection("products")
                .whereEqualTo("name", name)
                .get()
                .addOnSuccessListener(snapshot -> {
                    if (snapshot.isEmpty()) {
                        Toast.makeText(this, "No product found with that name",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }
                    for (var doc : snapshot.getDocuments()) {
                        doc.getReference().delete();
                    }
                    Toast.makeText(this, "Product removed", Toast.LENGTH_SHORT).show();
                    clearFields();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error: " + e.getMessage(),
                                Toast.LENGTH_LONG).show());
    }

    private void clearFields() {
        etFoodName.setText("");
        etPrice.setText("");
        etAddress.setText("");
        cbAvailable.setChecked(true);
        spProductType.setSelection(0);
    }
}