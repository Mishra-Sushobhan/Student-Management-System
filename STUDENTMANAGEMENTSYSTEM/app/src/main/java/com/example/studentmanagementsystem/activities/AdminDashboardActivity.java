package com.example.studentmanagementsystem.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.example.studentmanagementsystem.R;

public class AdminDashboardActivity extends AppCompatActivity {

    LinearLayout addStudent, addTeacher, viewStudents, logout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        // Initialize
        addStudent = findViewById(R.id.addStudent);
        addTeacher = findViewById(R.id.addTeacher);
        viewStudents = findViewById(R.id.viewStudents);
        logout = findViewById(R.id.logout);

        // Add Student
        addStudent.setOnClickListener(v ->
                startActivity(new Intent(this, AddStudentActivity.class)));

        // Add Teacher
        addTeacher.setOnClickListener(v ->
                startActivity(new Intent(this, AddUserActivity.class)));

        // View Students
        viewStudents.setOnClickListener(v -> {
            startActivity(new Intent(this, AdminStudentsActivity.class));
        });


        // Logout
        logout.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}