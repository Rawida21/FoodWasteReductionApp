package com.example.foodwastereductionapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdminActivity extends AppCompatActivity {

    LinearLayout btnManageProducts, btnViewReports, btnCloseAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnManageProducts = findViewById(R.id.btnManageProducts);
        btnViewReports = findViewById(R.id.btnViewReports);
        btnCloseAdmin = findViewById(R.id.btnCloseAdmin);

        btnManageProducts.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, TransactionActivity.class);
            startActivity(intent);
        });

        btnViewReports.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, ReportActivity.class);
            startActivity(intent);
        });

        btnCloseAdmin.setOnClickListener(v -> finish());
    }
}