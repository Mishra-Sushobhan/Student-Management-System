package com.example.studentmanagementsystem.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.example.studentmanagementsystem.R;

public class TeacherDashboardActivity extends AppCompatActivity {

    LinearLayout addAttendance, addMarks, viewStudents, sendNotification, logout;
    TextView teacherName;

    FirebaseFirestore db;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_dashboard);

        // 🔹 Initialize Firebase
        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        // 🔹 Connect UI
        teacherName = findViewById(R.id.teacherName);

        addAttendance = findViewById(R.id.addAttendance);
        addMarks = findViewById(R.id.addMarks);
        viewStudents = findViewById(R.id.viewStudents);
        sendNotification = findViewById(R.id.sendNotification);
        logout = findViewById(R.id.logout);

        // 🔥 Fetch teacher name
        if (auth.getCurrentUser() != null) {
            String uid = auth.getCurrentUser().getUid();

            db.collection("users").document(uid)
                    .get()
                    .addOnSuccessListener(doc -> {
                        if (doc.exists()) {
                            String name = doc.getString("name");
                            if (name != null) {
                                teacherName.setText("Welcome, " + name);
                            }
                        }
                    });
        }

        // 🔹 Add Attendance
        addAttendance.setOnClickListener(v ->
                startActivity(new Intent(TeacherDashboardActivity.this, SelectClassActivity.class)));

        // 🔹 Add Marks (FIXED → go to MarksActivity)
        addMarks.setOnClickListener(v ->
                startActivity(new Intent(TeacherDashboardActivity.this, MarksActivity.class)));

        // 🔹 View Students
        viewStudents.setOnClickListener(v ->
                startActivity(new Intent(TeacherDashboardActivity.this, StudentDashboardActivity.class)));

        // 🔹 Send Notification (YOUR FEATURE)
        sendNotification.setOnClickListener(v ->
                startActivity(new Intent(TeacherDashboardActivity.this, NotificationActivity.class)));

        viewStudents.setOnClickListener(v -> {
            startActivity(new Intent(this, TeacherViewStudentsActivity.class));
        });

        // 🔹 Logout
        logout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(TeacherDashboardActivity.this, LoginActivity.class));
            finish();
        });
    }
}