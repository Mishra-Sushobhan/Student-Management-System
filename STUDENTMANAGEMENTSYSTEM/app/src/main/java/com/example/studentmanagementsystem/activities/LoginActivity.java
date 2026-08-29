package com.example.studentmanagementsystem.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.example.studentmanagementsystem.R;

public class LoginActivity extends AppCompatActivity {

    EditText email, password;
    Button loginBtn;

    FirebaseAuth auth;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        loginBtn = findViewById(R.id.loginBtn);

        loginBtn.setOnClickListener(v -> {

            auth.signInWithEmailAndPassword(
                    email.getText().toString(),
                    password.getText().toString()
            ).addOnCompleteListener(task -> {

                if (task.isSuccessful()) {

                    String uid = auth.getCurrentUser().getUid();

                    // 🔥 Fetch role from Firestore
                    db.collection("users").document(uid)
                            .get()
                            .addOnSuccessListener(document -> {

                                if (document.exists()) {

                                    String role = document.getString("role");

                                    if (role == null) {
                                        Toast.makeText(this, "Role not assigned", Toast.LENGTH_SHORT).show();
                                        return;
                                    }

                                    switch (role) {

                                        case "admin":
                                            startActivity(new Intent(this, AdminDashboardActivity.class));
                                            break;

                                        case "teacher":
                                            startActivity(new Intent(this, TeacherDashboardActivity.class));
                                            break;

                                        case "student":
                                            startActivity(new Intent(this, StudentDashboardActivity.class));
                                            break;

                                        default:
                                            Toast.makeText(this, "Invalid role", Toast.LENGTH_SHORT).show();
                                    }

                                    finish();

                                } else {
                                    Toast.makeText(this, "User data not found", Toast.LENGTH_SHORT).show();
                                }
                            });

                } else {
                    Toast.makeText(this, "Login Failed", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}