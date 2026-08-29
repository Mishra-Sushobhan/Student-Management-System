package com.example.studentmanagementsystem.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.example.studentmanagementsystem.R;

public class StudentDashboardActivity extends AppCompatActivity {

    // 🔹 Buttons (Cards)
    LinearLayout viewResult, viewAttendance, viewNotification, profile, logout;

    // 🔹 UI
    TextView studentName;

    // 🔹 Firebase
    FirebaseFirestore db;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        // 🔹 Initialize Firebase
        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        // 🔹 UI Elements
        studentName = findViewById(R.id.studentName);

        // 🔹 Card Click Areas
        viewResult = findViewById(R.id.viewResult);
        viewAttendance = findViewById(R.id.viewAttendance);
        viewNotification = findViewById(R.id.viewNotification);
        profile = findViewById(R.id.profile);
        logout = findViewById(R.id.logout); // ✅ FIX ADDED

        // 🔥 FETCH STUDENT NAME
        if (auth.getCurrentUser() != null) {
            String uid = auth.getCurrentUser().getUid();

            db.collection("users").document(uid)
                    .get()
                    .addOnSuccessListener(doc -> {
                        if (doc.exists()) {
                            String name = doc.getString("name");
                            if (name != null) {
                                studentName.setText("Welcome, " + name);
                            }
                        }
                    });
        }

        // 🔹 NAVIGATION

        // ✅ View Result
        viewResult.setOnClickListener(v ->
                startActivity(new Intent(this, ViewResultActivity.class)));

        // ✅ View Attendance
        viewAttendance.setOnClickListener(v ->
                startActivity(new Intent(this, ViewAttendanceActivity.class)));

        // ✅ View Notifications
        viewNotification.setOnClickListener(v ->
                startActivity(new Intent(this, StudentNotificationActivity.class)));

        // ✅ Profile
        profile.setOnClickListener(v ->
                startActivity(new Intent(this, StudentProfileActivity.class)));

        // ✅ LOGOUT (FIXED)
        logout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();

            startActivity(new Intent(StudentDashboardActivity.this, LoginActivity.class));
            finish();
        });
    }
}