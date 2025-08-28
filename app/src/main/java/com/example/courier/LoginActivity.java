package com.example.courier;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;

public class LoginActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize FirebaseAuth
        mAuth = FirebaseAuth.getInstance();

        // Check if user is already logged in
        SharedPreferences sharedPreferences = getSharedPreferences("CourierAppPrefs", MODE_PRIVATE);
        String loggedInRole = sharedPreferences.getString("loggedInRole", "");

        if (!loggedInRole.isEmpty()) {
            // Redirect based on the role
            redirectToRoleActivity(loggedInRole);
            return;
        }

        setContentView(R.layout.login_activity); // Linking to the XML layout

        // Initialize UI components
        EditText emailEditText = findViewById(R.id.emailEditText);
        EditText passwordEditText = findViewById(R.id.passwordEditText);
        Button loginButton = findViewById(R.id.loginButton);
        Button loginAdminButton = findViewById(R.id.loginAdminButton);
        Button loginRiderButton = findViewById(R.id.loginRiderButton);
        Button goToSignupButton = findViewById(R.id.btn_go_tosignup);
        Button signupRiderButton = findViewById(R.id.signupRiderButton);

        // Rider login logic
        loginRiderButton.setOnClickListener(v -> handleLogin(emailEditText, passwordEditText, "Rider", RiderActivity.class));

        // Admin login logic with default credentials
        loginAdminButton.setOnClickListener(v -> {
            String email = emailEditText.getText().toString().trim();
            String password = passwordEditText.getText().toString().trim();

            // Default admin credentials
            String defaultAdminEmail = "admin@courier.com";
            String defaultAdminPassword = "admin123";

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show();
            } else if (email.equals(defaultAdminEmail) && password.equals(defaultAdminPassword)) {
                // Successful admin login
                saveLoginState("Admin");
                startActivity(new Intent(LoginActivity.this, AdminActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Invalid Admin credentials", Toast.LENGTH_SHORT).show();
            }
        });

        // User login logic
        loginButton.setOnClickListener(v -> handleLogin(emailEditText, passwordEditText, "User", MainActivity.class));

        // Go to SignupActivity
        goToSignupButton.setOnClickListener(v -> startActivity(new Intent(LoginActivity.this, SignupActivity.class)));

        // Navigate to SignupRiderActivity
        signupRiderButton.setOnClickListener(v -> startActivity(new Intent(LoginActivity.this, SignupRider.class)));
    }

    /**
     * Handle login process based on role
     */
    private void handleLogin(EditText emailEditText, EditText passwordEditText, String role, Class<?> activityClass) {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show();
        } else {
            mAuth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(this, task -> {
                        if (task.isSuccessful()) {
                            FirebaseUser user = mAuth.getCurrentUser();
                            if (user != null) {
                                saveLoginState(role);
                                startActivity(new Intent(LoginActivity.this, activityClass));
                                finish();
                            }
                        } else {
                            handleLoginError(task.getException());
                        }
                    });
        }
    }

    /**
     * Handle login errors
     */
    private void handleLoginError(Exception exception) {
        try {
            throw exception;
        } catch (FirebaseAuthInvalidCredentialsException e) {
            Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
        } catch (FirebaseAuthInvalidUserException e) {
            Toast.makeText(this, "User does not exist", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Authentication failed", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Redirect to the activity based on role
     */
    private void redirectToRoleActivity(String role) {
        Class<?> activityClass;
        switch (role) {
            case "Admin":
                activityClass = AdminActivity.class;
                break;
            case "User":
                activityClass = MainActivity.class;
                break;
            case "Rider":
                activityClass = RiderActivity.class;
                break;
            default:
                return;
        }
        startActivity(new Intent(LoginActivity.this, activityClass));
        finish();
    }

    /**
     * Save login state in SharedPreferences
     */
    private void saveLoginState(String role) {
        SharedPreferences sharedPreferences = getSharedPreferences("CourierAppPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("loggedInRole", role);
        editor.apply();
    }
}
