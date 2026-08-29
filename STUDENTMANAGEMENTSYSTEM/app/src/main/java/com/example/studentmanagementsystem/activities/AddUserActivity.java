package com.example.studentmanagementsystem.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.example.studentmanagementsystem.R;

import java.util.HashMap;

public class AddUserActivity extends AppCompatActivity {

    EditText email, password;
    Button createBtn;

    FirebaseAuth auth;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_user);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        createBtn = findViewById(R.id.createBtn);

        createBtn.setOnClickListener(v -> createUser());
    }

    private void createUser() {

        String emailStr = email.getText().toString().trim();
        String passwordStr = password.getText().toString().trim();

        // 🔴 Validation
        if (TextUtils.isEmpty(emailStr) || TextUtils.isEmpty(passwordStr)) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        auth.createUserWithEmailAndPassword(emailStr, passwordStr)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {

                        String uid = auth.getCurrentUser().getUid();

                        // ✅ FIX: ROLE HARD-CODED
                        HashMap<String, Object> map = new HashMap<>();
                        map.put("email", emailStr);
                        map.put("role", "teacher");

                        db.collection("users").document(uid).set(map);

                        Toast.makeText(this, "Teacher Created Successfully", Toast.LENGTH_SHORT).show();

                        // 🔹 Clear fields
                        email.setText("");
                        password.setText("");
                    } else {
                        Toast.makeText(this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}