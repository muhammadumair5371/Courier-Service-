package com.example.courier;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class SignupActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private FirebaseFirestore mFirestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.signup_activity);

        // Initialize Firebase Auth and Firestore
        mAuth = FirebaseAuth.getInstance();
        mFirestore = FirebaseFirestore.getInstance();

        // Initialize views based on XML
        EditText nameEditText = findViewById(R.id.nameEditText);
        EditText cnicEditText = findViewById(R.id.cnicEditText);
        EditText emailEditText = findViewById(R.id.emailEditText);
        EditText passwordEditText = findViewById(R.id.passwordEditText);
        EditText bankNameEditText = findViewById(R.id.bankNameEditText);
        EditText bankTitleEditText = findViewById(R.id.bankTitleEditText);
        EditText bankIbanEditText = findViewById(R.id.bankIbanEditText);
        Button signupButton = findViewById(R.id.signupUserButton);
        Button goToLoginButton = findViewById(R.id.goToLoginButton);

        // Signup button logic
        signupButton.setOnClickListener(v -> {
            String name = nameEditText.getText().toString().trim();
            String cnic = cnicEditText.getText().toString().trim();
            String email = emailEditText.getText().toString().trim();
            String password = passwordEditText.getText().toString().trim();
            String bankName = bankNameEditText.getText().toString().trim();
            String bankTitle = bankTitleEditText.getText().toString().trim();
            String bankIban = bankIbanEditText.getText().toString().trim();

            if (name.isEmpty() || cnic.isEmpty() || email.isEmpty() || password.isEmpty() || bankName.isEmpty() || bankTitle.isEmpty() || bankIban.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            } else {
                // Firebase Authentication for signup
                mAuth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(this, task -> {
                            if (task.isSuccessful()) {
                                // Get FirebaseUser after successful signup
                                FirebaseUser user = mAuth.getCurrentUser();

                                if (user != null) {
                                    String userId = user.getUid();
                                    User userData = new User(name, cnic, email, bankName, bankTitle, bankIban);

                                    // Save additional user data to Firestore
                                    mFirestore.collection("users").document(userId)
                                            .set(userData)
                                            .addOnCompleteListener(databaseTask -> {
                                                if (databaseTask.isSuccessful()) {
                                                    Toast.makeText(SignupActivity.this, "Signup successful!", Toast.LENGTH_SHORT).show();
                                                    Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                                                    startActivity(intent);
                                                    finish();
                                                } else {
                                                    String errorMessage = databaseTask.getException() != null ? databaseTask.getException().getMessage() : "Error saving data";
                                                    Toast.makeText(SignupActivity.this, "Failed to save user data: " + errorMessage, Toast.LENGTH_SHORT).show();
                                                }
                                            });
                                }
                            } else {
                                String errorMessage = task.getException() != null ? task.getException().getMessage() : "Signup failed";
                                Toast.makeText(SignupActivity.this, "Signup failed: " + errorMessage, Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });

        // Go to Login button logic
        goToLoginButton.setOnClickListener(v -> {
            // Redirect to LoginActivity
            Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
            startActivity(intent);
            finish(); // Close SignupActivity
        });
    }

    // User model class for saving user data in Firestore
    public static class User {
        public String name, cnic, email, bankName, bankTitle, bankIban;

        public User(String name, String cnic, String email, String bankName, String bankTitle, String bankIban) {
            this.name = name;
            this.cnic = cnic;
            this.email = email;
            this.bankName = bankName;
            this.bankTitle = bankTitle;
            this.bankIban = bankIban;
        }
    }
}
