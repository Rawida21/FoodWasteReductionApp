package com.example.foodwastereductionapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {

    EditText edtFullName, edtRegisterEmail, edtRegisterPassword;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtFullName = findViewById(R.id.edtFullName);
        edtRegisterEmail = findViewById(R.id.edtRegisterEmail);
        edtRegisterPassword = findViewById(R.id.edtRegisterPassword);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {

            String name = edtFullName.getText().toString().trim();
            String email = edtRegisterEmail.getText().toString().trim();
            String password = edtRegisterPassword.getText().toString().trim();

            if (name.isEmpty()) {

                edtFullName.setError("Please enter your full name");
                edtFullName.requestFocus();

            } else if (email.isEmpty()) {

                edtRegisterEmail.setError("Please enter your email");
                edtRegisterEmail.requestFocus();

            } else if (!email.contains("@")) {

                edtRegisterEmail.setError("Please enter a valid email");
                edtRegisterEmail.requestFocus();

            } else if (password.isEmpty()) {

                edtRegisterPassword.setError("Please enter your password");
                edtRegisterPassword.requestFocus();

            } else if (password.length() < 4) {

                edtRegisterPassword.setError("Password must be at least 4 characters");
                edtRegisterPassword.requestFocus();

            } else {

                getSharedPreferences("UserData", MODE_PRIVATE)
                        .edit()
                        .putString("email", email)
                        .putString("password", password)
                        .apply();

                Toast.makeText(RegisterActivity.this,
                        "Account created successfully",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(RegisterActivity.this,
                        LoginActivity.class);

                startActivity(intent);
                finish();
            }
        });
    }
}