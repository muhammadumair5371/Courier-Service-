package com.example.courier;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseUser;

public class SignupRider extends AppCompatActivity {

    private TextInputEditText emailEditText, passwordEditText;
    private MaterialButton signupRiderButton, goToLoginButton;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.signup_rider);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // Initialize Views
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        signupRiderButton = findViewById(R.id.signupRiderButton);
        goToLoginButton = findViewById(R.id.goToLoginButton);

        // Signup Button Click Listener
        signupRiderButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailEditText.getText().toString().trim();
                String password = passwordEditText.getText().toString().trim();

                if (email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(SignupRider.this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
                } else if (password.length() < 6) {
                    Toast.makeText(SignupRider.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
                } else {
                    signupUser(email, password);
                }
            }
        });

        // Go to Login Button Click Listener
        goToLoginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignupRider.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void signupUser(String email, String password) {
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        // Signup successful
                        FirebaseUser user = mAuth.getCurrentUser();
                        Toast.makeText(SignupRider.this, "Signup Successful", Toast.LENGTH_SHORT).show();

                        // Navigate to the next screen
                        Intent intent = new Intent(SignupRider.this, LoginActivity.class); // Replace with your Rider Dashboard
                        startActivity(intent);
                        finish();
                    } else {
                        // Signup failed
                        if (task.getException() instanceof FirebaseAuthUserCollisionException) {
                            Toast.makeText(SignupRider.this, "Email already registered", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(SignupRider.this, "Signup Failed: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }
}
