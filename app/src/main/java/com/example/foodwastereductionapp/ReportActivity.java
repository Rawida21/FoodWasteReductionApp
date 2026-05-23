package com.example.foodwastereductionapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ReportActivity extends AppCompatActivity {

    TextView txtReport;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_report);

        txtReport = findViewById(R.id.txtReport);
        databaseHelper = new DatabaseHelper(this);

        displayProducts();
    }

    private void displayProducts() {

        Cursor cursor = databaseHelper.getAllProducts();

        StringBuilder report = new StringBuilder();
        report.append("Food Product Report\n\n");

        if (cursor.getCount() == 0) {

            report.append("No products found.");

        } else {

            while (cursor.moveToNext()) {

                report.append("ID: ")
                        .append(cursor.getInt(0))
                        .append("\n");

                report.append("Product Name: ")
                        .append(cursor.getString(1))
                        .append("\n");

                report.append("Category: ")
                        .append(cursor.getString(2))
                        .append("\n");

                report.append("Expiry Date: ")
                        .append(cursor.getString(3))
                        .append("\n");

                report.append("Price: ")
                        .append(cursor.getDouble(4))
                        .append(" OMR\n");

                report.append("Discount: ")
                        .append(cursor.getDouble(5))
                        .append("%\n");

                report.append("Quantity: ")
                        .append(cursor.getInt(6))
                        .append("\n");

                report.append("\n-----------------------------\n\n");
            }
        }

        cursor.close();

        txtReport.setText(report.toString());
    }
}