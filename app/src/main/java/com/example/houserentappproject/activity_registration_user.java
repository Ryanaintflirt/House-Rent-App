package com.example.houserentappproject;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class activity_registration_user extends AppCompatActivity {
    private EditText userFullName, userEmail, userPassword, userContact;
    private Button btnRegister;
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_user);
        // Initialize database helper
        dbHelper = new DBHelper(this);
        // Initialize views
        initializeViews();
        // Set up click listeners
        setupClickListeners();
    }
    private void initializeViews() {
        userFullName = findViewById(R.id.id_fullname_newuser);
        userEmail = findViewById(R.id.id_email_newuser);
        userPassword = findViewById(R.id.id_password_newuser);
        userContact = findViewById(R.id.id_mobileno_newuser);
        btnRegister = findViewById(R.id.btn_regitser);
    }
    private void setupClickListeners() {
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                registerUser();
            }
        });
    }
    private void registerUser() {
        String name = userFullName.getText().toString().trim();
        String email = userEmail.getText().toString().trim();
        String password = userPassword.getText().toString().trim();
        String mobileNo = userContact.getText().toString().trim();
        // Validate input
        if (!validateInput(name, email, password, mobileNo)) {
            return;
        }
        // Check if email already exists
        if (dbHelper.checkUserEmail(email)) {
            userEmail.setError("Email already registered");
            userEmail.requestFocus();
            return;
        }
        // Register user in database
        boolean success = dbHelper.registerUser(name, email, password, mobileNo);
        if (success) {
            Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show();
            // Navigate to success page
            Intent intent = new Intent(this, activity_reg_successful.class);
            intent.putExtra("name", name);
            intent.putExtra("email", email);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Registration failed. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }
    private boolean validateInput(String name, String email, String password, String mobileNo) {
        // Validate name
        if (TextUtils.isEmpty(name)) {
            userFullName.setError("Full name is required");
            userFullName.requestFocus();
            return false;
        }
        if (name.length() < 2) {
            userFullName.setError("Name must be at least 2 characters");
            userFullName.requestFocus();
            return false;
        }
        // Validate email
        if (TextUtils.isEmpty(email)) {
            userEmail.setError("Email is required");
            userEmail.requestFocus();
            return false;
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            userEmail.setError("Please enter a valid email");
            userEmail.requestFocus();
            return false;
        }
        // Validate password
        if (TextUtils.isEmpty(password)) {
            userPassword.setError("Password is required");
            userPassword.requestFocus();
            return false;
        }
        if (password.length() < 6) {
            userPassword.setError("Password must be at least 6 characters");
            userPassword.requestFocus();
            return false;
        }
        // Validate mobile number
        if (TextUtils.isEmpty(mobileNo)) {
            userContact.setError("Mobile number is required");
            userContact.requestFocus();
            return false;
        }
        if (mobileNo.length() < 10 || !mobileNo.matches("\\d+")) {
            userContact.setError("Please enter a valid mobile number");
            userContact.requestFocus();
            return false;
        }
        return true;
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
