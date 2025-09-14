package com.example.houserentappproject;

import static android.content.ContentValues.TAG;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;

public class activity_login_user extends AppCompatActivity {

    private EditText emailEt, passwordEt;
    private Button btnSignIn;
    private TextView tvRegister;
    private ImageView imgGoogleSignIn;
    private DBHelper dbHelper;
    private GoogleSignInClient mGoogleSignInClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_user);

        // Initialize database helper
        dbHelper = new DBHelper(this);

        // Initialize views
        initializeViews();

        // Set up Google Sign In
        setupGoogleSignIn();

        // Set up click listeners
        setupClickListeners();
    }

    private void initializeViews() {
        emailEt = findViewById(R.id.email_et);
        passwordEt = findViewById(R.id.password_et);
        btnSignIn = findViewById(R.id.btn_sign_in);
        tvRegister = findViewById(R.id.id_linkto_register);
        imgGoogleSignIn = findViewById(R.id.img_google_sign_in);
    }

    private void setupGoogleSignIn() {
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .build();

        mGoogleSignInClient = GoogleSignIn.getClient(this, gso);
    }

    private void setupClickListeners() {
        // Regular email/password sign in
        btnSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performEmailLogin();
            }
        });

        // Google sign in
        imgGoogleSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                signInWithGoogle();
            }
        });

        // Register link
        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to registration activity
                Intent intent = new Intent(activity_login_user.this, activity_registration_user.class);
                startActivity(intent);
            }
        });
    }

    private void performEmailLogin() {
        String email = emailEt.getText().toString().trim();
        String password = passwordEt.getText().toString().trim();

        // Validate input
        if (TextUtils.isEmpty(email)) {
            emailEt.setError("Email is required");
            emailEt.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            passwordEt.setError("Password is required");
            passwordEt.requestFocus();
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailEt.setError("Please enter a valid email");
            emailEt.requestFocus();
            return;
        }

        // Validate login credentials
        if (dbHelper.validateLogin(email, password)) {
            // Login successful
            String userName = dbHelper.getUserName(email);
            String userType = dbHelper.getUserType(email);
            
            Toast.makeText(this, "Welcome back, " + userName + "!", Toast.LENGTH_SHORT).show();
            
            // Navigate based on user type
            if ("admin".equals(userType)) {
                // Navigate to admin dashboard
                Intent intent = new Intent(this, AdminActivity.class);
                intent.putExtra("user_email", email);
                intent.putExtra("user_name", userName);
                startActivity(intent);
            } else {
                // Navigate to user dashboard
                Intent intent = new Intent(this, activity_selectcity.class);
                intent.putExtra("user_email", email);
                intent.putExtra("user_name", userName);
                startActivity(intent);
            }
            
            finish(); // Close login activity
        } else {
            // Login failed
            Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
        }
    }

    private void signInWithGoogle() {
        Intent signInIntent = mGoogleSignInClient.getSignInIntent();
        startActivityForResult(signInIntent, 100);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 100) {
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
            handleSignInResult(task);
        }
    }

    private void handleSignInResult(Task<GoogleSignInAccount> task) {
        try {
            GoogleSignInAccount account = task.getResult(ApiException.class);
            onLoggedInWithGoogle(account);
        } catch (ApiException e) {
            Log.w(TAG, "signInResult:failed code=" + e.getStatusCode());
            Toast.makeText(this, "Google Sign In failed", Toast.LENGTH_SHORT).show();
        }
    }

    private void onLoggedInWithGoogle(GoogleSignInAccount googleSignInAccount) {
        // Check if user exists in database, if not create account
        String email = googleSignInAccount.getEmail();
        String name = googleSignInAccount.getDisplayName();
        
        if (!dbHelper.checkUserEmail(email)) {
            // Create new user account
            boolean success = dbHelper.registerUser(name, email, "google_user", "");
            if (!success) {
                Toast.makeText(this, "Failed to create account", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        // Navigate to success page
        Intent intent = new Intent(this, activity_successful_google_signin.class);
        intent.putExtra(activity_successful_google_signin.GOOGLE_ACCOUNT, googleSignInAccount);
        startActivity(intent);
        finish();
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}