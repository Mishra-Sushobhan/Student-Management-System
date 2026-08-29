package com.example.studentmanagementsystem.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.studentmanagementsystem.R;

public class DashboardActivity extends AppCompatActivity {

    Button addStudent, viewStudent, attendance, marks, results;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        addStudent = findViewById(R.id.addStudent);
        viewStudent = findViewById(R.id.viewStudent);
        attendance = findViewById(R.id.attendance);
        marks = findViewById(R.id.marks);
        results = findViewById(R.id.results);

        addStudent.setOnClickListener(v -> startActivity(new Intent(this, AddStudentActivity.class)));
        viewStudent.setOnClickListener(v -> startActivity(new Intent(this, ViewStudentActivity.class)));
        attendance.setOnClickListener(v -> startActivity(new Intent(this, AttendanceActivity.class)));
        marks.setOnClickListener(v -> startActivity(new Intent(this, MarksActivity.class)));
        results.setOnClickListener(v -> startActivity(new Intent(this, ResultActivity.class)));
    }
}