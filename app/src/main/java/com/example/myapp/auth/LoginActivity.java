package com.example.myapp.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapp.MainActivity;
import com.example.myapp.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class LoginActivity extends AppCompatActivity {
    private FirebaseAuth mAuth;
    private EditText emailEt, passEt;
    private ProgressBar progress;


    @Override protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_login);
        mAuth = FirebaseAuth.getInstance();
        emailEt = findViewById(R.id.email);
        passEt = findViewById(R.id.password);
        progress = findViewById(R.id.progressBar);
        Button btn = findViewById(R.id.btnSignIn);
        btn.setOnClickListener(v -> signIn());
    }

    @Override protected void onStart() {
        super.onStart();
        FirebaseUser user = mAuth.getCurrentUser();
        if (user != null) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }
    }

    private void signIn() {
        String email = emailEt.getText().toString().trim();
        String pass = passEt.getText().toString().trim();
        if (email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Enter email & password", Toast.LENGTH_SHORT).show();
            return;
        }
        progress.setVisibility(ProgressBar.VISIBLE);
        mAuth.signInWithEmailAndPassword(email, pass).addOnCompleteListener(task -> {
            progress.setVisibility(ProgressBar.GONE);
            if (task.isSuccessful()) {
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Auth failed: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}

