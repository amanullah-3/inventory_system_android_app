package com.simpleinventory;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private List<Product> productList;
    private LinearLayout productListContainer;
    private EditText nameInput, quantityInput, priceInput, categoryInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize product list with sample data
        productList = new ArrayList<>();
        addSampleProducts();

        // Setup product list container
        productListContainer = findViewById(R.id.product_list_container);

        // Setup input fields
        nameInput = findViewById(R.id.input_name);
        quantityInput = findViewById(R.id.input_quantity);
        priceInput = findViewById(R.id.input_price);
        categoryInput = findViewById(R.id.input_category);

        // Setup add button
        Button addButton = findViewById(R.id.btn_add);
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addProduct();
            }
        });

        // Display initial products
        updateProductList();
    }

    private void addSampleProducts() {
        productList.add(new Product("Laptop", 5, 999.99, "Electronics"));
        productList.add(new Product("Office Chair", 15, 199.99, "Furniture"));
        productList.add(new Product("Notebook", 8, 5.99, "Stationery"));
        productList.add(new Product("Desk Lamp", 12, 49.99, "Furniture"));
        productList.add(new Product("Mouse", 25, 29.99, "Electronics"));
    }

    private void addProduct() {
        String name = nameInput.getText().toString().trim();
        String quantityStr = quantityInput.getText().toString().trim();
        String priceStr = priceInput.getText().toString().trim();
        String category = categoryInput.getText().toString().trim();

        if (name.isEmpty() || quantityStr.isEmpty() || priceStr.isEmpty() || category.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int quantity = Integer.parseInt(quantityStr);
            double price = Double.parseDouble(priceStr);

            Product newProduct = new Product(name, quantity, price, category);
            productList.add(newProduct);
            updateProductList();

            // Clear input fields
            nameInput.setText("");
            quantityInput.setText("");
            priceInput.setText("");
            categoryInput.setText("");

            Toast.makeText(this, "Product added successfully!", Toast.LENGTH_SHORT).show();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateProductList() {
        productListContainer.removeAllViews();
        
        for (Product product : productList) {
            View productView = LayoutInflater.from(this).inflate(R.layout.item_product, productListContainer, false);
            
            TextView nameText = productView.findViewById(R.id.product_name);
            TextView categoryText = productView.findViewById(R.id.product_category);
            TextView priceText = productView.findViewById(R.id.product_price);
            TextView quantityText = productView.findViewById(R.id.product_quantity);
            
            nameText.setText(product.getName());
            categoryText.setText(product.getCategory());
            priceText.setText(product.getFormattedPrice());
            quantityText.setText("Qty: " + product.getQuantity());
            
            // Change text color for low stock
            if (product.isLowStock()) {
                quantityText.setTextColor(0xFFFF0000); // Red color
            } else {
                quantityText.setTextColor(0xFF000000); // Black color
            }
            
            productListContainer.addView(productView);
        }
    }
}