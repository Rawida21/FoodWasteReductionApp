package com.example.foodwastereductionapp;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class TransactionActivity extends AppCompatActivity {

    EditText edtProductId, edtProductName, edtCategory, edtExpiryDate, edtOriginalPrice, edtDiscount, edtQuantity;
    TextView txtFinalPrice;
    Button btnCalculate, btnInsert, btnUpdate, btnDelete, btnReset, btnClose;
    DatabaseHelper databaseHelper;

    double finalPrice = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_transaction);

        databaseHelper = new DatabaseHelper(this);

        edtProductId = findViewById(R.id.edtProductId);
        edtProductName = findViewById(R.id.edtProductName);
        edtCategory = findViewById(R.id.edtCategory);
        edtExpiryDate = findViewById(R.id.edtExpiryDate);
        edtOriginalPrice = findViewById(R.id.edtOriginalPrice);
        edtDiscount = findViewById(R.id.edtDiscount);
        edtQuantity = findViewById(R.id.edtQuantity);
        txtFinalPrice = findViewById(R.id.txtFinalPrice);

        btnCalculate = findViewById(R.id.btnCalculate);
        btnInsert = findViewById(R.id.btnInsert);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnReset = findViewById(R.id.btnReset);
        btnClose = findViewById(R.id.btnClose);

        btnCalculate.setOnClickListener(v -> calculateFinalPrice());
        btnInsert.setOnClickListener(v -> insertProduct());
        btnUpdate.setOnClickListener(v -> updateProduct());
        btnDelete.setOnClickListener(v -> deleteProduct());
        btnReset.setOnClickListener(v -> clearFields());
        btnClose.setOnClickListener(v -> finish());
    }

    private void calculateFinalPrice() {
        String priceText = edtOriginalPrice.getText().toString().trim();
        String discountText = edtDiscount.getText().toString().trim();
        String quantityText = edtQuantity.getText().toString().trim();

        if (priceText.isEmpty() || discountText.isEmpty() || quantityText.isEmpty()) {
            Toast.makeText(this, "Please enter price, discount, and quantity", Toast.LENGTH_SHORT).show();
            return;
        }

        double originalPrice = Double.parseDouble(priceText);
        double discount = Double.parseDouble(discountText);
        int quantity = Integer.parseInt(quantityText);

        double discountedPrice = originalPrice - (originalPrice * discount / 100);
        finalPrice = discountedPrice * quantity;

        txtFinalPrice.setText("Final Price: " + String.format("%.3f", finalPrice) + " OMR");
    }

    private boolean validateInputs() {
        if (edtProductName.getText().toString().trim().isEmpty()
                || edtCategory.getText().toString().trim().isEmpty()
                || edtExpiryDate.getText().toString().trim().isEmpty()
                || edtOriginalPrice.getText().toString().trim().isEmpty()
                || edtDiscount.getText().toString().trim().isEmpty()
                || edtQuantity.getText().toString().trim().isEmpty()) {

            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void insertProduct() {
        if (!validateInputs()) return;

        String productName = edtProductName.getText().toString().trim();
        String category = edtCategory.getText().toString().trim();
        String expiryDate = edtExpiryDate.getText().toString().trim();
        double price = Double.parseDouble(edtOriginalPrice.getText().toString().trim());
        double discount = Double.parseDouble(edtDiscount.getText().toString().trim());
        int quantity = Integer.parseInt(edtQuantity.getText().toString().trim());

        boolean inserted = databaseHelper.insertProduct(productName, category, expiryDate, price, discount, quantity);

        if (inserted) {
            Toast.makeText(this, "Product inserted successfully", Toast.LENGTH_SHORT).show();
            clearFields();
        } else {
            Toast.makeText(this, "Insert failed", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateProduct() {
        String id = edtProductId.getText().toString().trim();

        if (id.isEmpty()) {
            edtProductId.setError("Enter Product ID to update");
            return;
        }

        if (!validateInputs()) return;

        SQLiteDatabase db = databaseHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("product_name", edtProductName.getText().toString().trim());
        values.put("category", edtCategory.getText().toString().trim());
        values.put("expiry_date", edtExpiryDate.getText().toString().trim());
        values.put("price", Double.parseDouble(edtOriginalPrice.getText().toString().trim()));
        values.put("discount", Double.parseDouble(edtDiscount.getText().toString().trim()));
        values.put("quantity", Integer.parseInt(edtQuantity.getText().toString().trim()));

        int result = db.update("products", values, "id=?", new String[]{id});

        if (result > 0) {
            Toast.makeText(this, "Product updated successfully", Toast.LENGTH_SHORT).show();
            clearFields();
        } else {
            Toast.makeText(this, "Product not found", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteProduct() {
        String id = edtProductId.getText().toString().trim();

        if (id.isEmpty()) {
            edtProductId.setError("Enter Product ID to delete");
            return;
        }

        SQLiteDatabase db = databaseHelper.getWritableDatabase();
        int result = db.delete("products", "id=?", new String[]{id});

        if (result > 0) {
            Toast.makeText(this, "Product deleted successfully", Toast.LENGTH_SHORT).show();
            clearFields();
        } else {
            Toast.makeText(this, "Product not found", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearFields() {
        edtProductId.setText("");
        edtProductName.setText("");
        edtCategory.setText("");
        edtExpiryDate.setText("");
        edtOriginalPrice.setText("");
        edtDiscount.setText("");
        edtQuantity.setText("");
        txtFinalPrice.setText("Final Price: 0.000 OMR");
    }
}