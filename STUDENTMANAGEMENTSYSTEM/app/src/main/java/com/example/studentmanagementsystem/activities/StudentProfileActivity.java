package com.example.studentmanagementsystem.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.example.studentmanagementsystem.R;

public class StudentProfileActivity extends AppCompatActivity {

    TextView name, email, className, roll;
    FirebaseFirestore db;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_profile);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        className = findViewById(R.id.className);
        roll = findViewById(R.id.roll);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        String uid = auth.getCurrentUser().getUid();

        db.collection("users").document(uid)
                .get()
                .addOnSuccessListener(doc -> {

                    if (doc.exists()) {
                        name.setText("Name: " + doc.getString("name"));
                        email.setText("Email: " + doc.getString("email"));
                        className.setText("Class: " + doc.getString("class"));
                        roll.setText("Roll: " + doc.getString("roll"));
                    }
                });
    }
}