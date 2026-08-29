package com.example.studentmanagementsystem.activities;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;
import com.example.studentmanagementsystem.R;

import java.util.HashMap;

public class AddStudentActivity extends AppCompatActivity {

    EditText name, rollNo, cgpa, attendance;
    Spinner yearSpinner;
    Button addBtn;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        name = findViewById(R.id.name);
        rollNo = findViewById(R.id.rollNo);
        cgpa = findViewById(R.id.cgpa);
        attendance = findViewById(R.id.attendance);
        yearSpinner = findViewById(R.id.yearSpinner);
        addBtn = findViewById(R.id.addBtn);

        db = FirebaseFirestore.getInstance();

        String[] years = {"1st Year", "2nd Year", "3rd Year", "4th Year"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, years);
        yearSpinner.setAdapter(adapter);

        addBtn.setOnClickListener(v -> addStudent());
    }

    private void addStudent() {

        String sName = name.getText().toString();
        String sRoll = rollNo.getText().toString();
        String sYear = yearSpinner.getSelectedItem().toString();
        double sCgpa = Double.parseDouble(cgpa.getText().toString());
        int sAttendance = Integer.parseInt(attendance.getText().toString());

        HashMap<String, Object> student = new HashMap<>();
        student.put("name", sName);
        student.put("rollNo", sRoll);
        student.put("year", sYear);
        student.put("cgpa", sCgpa);
        student.put("attendance", sAttendance);

        db.collection("students")
                .add(student)
                .addOnSuccessListener(doc -> {
                    Toast.makeText(this, "Student Added", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}