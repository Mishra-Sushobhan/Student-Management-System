package com.example.studentmanagementsystem.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.studentmanagementsystem.R;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class MarksActivity extends AppCompatActivity {

    EditText etClass, etRegNo, etSemester, etDSA, etSWE;
    Button btnSubmit;

    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_marks);

        // 🔹 Connect Views
        etClass = findViewById(R.id.etClass);
        etRegNo = findViewById(R.id.etRegNo);
        etSemester = findViewById(R.id.etSemester);
        etDSA = findViewById(R.id.etDSA);
        etSWE = findViewById(R.id.etSWE);
        btnSubmit = findViewById(R.id.btnSubmit);

        databaseReference = FirebaseDatabase.getInstance().getReference("Marks");

        // ✅ BUTTON CLICK CHECK
        btnSubmit.setOnClickListener(v -> {
            Toast.makeText(this, "Button Clicked", Toast.LENGTH_SHORT).show(); // DEBUG
            addMarks();
        });
    }

    private void addMarks() {

        // 🔹 DEBUG CHECK
        Toast.makeText(this, "Inside addMarks()", Toast.LENGTH_SHORT).show();

        String className = etClass.getText().toString().trim();
        String regNo = etRegNo.getText().toString().trim();
        String semester = etSemester.getText().toString().trim();
        String dsa = etDSA.getText().toString().trim();
        String swe = etSWE.getText().toString().trim();

        if (TextUtils.isEmpty(className) || TextUtils.isEmpty(regNo)
                || TextUtils.isEmpty(semester) || TextUtils.isEmpty(dsa)
                || TextUtils.isEmpty(swe)) {

            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        HashMap<String, Object> marksMap = new HashMap<>();
        marksMap.put("DSA", Integer.parseInt(dsa));
        marksMap.put("SWE", Integer.parseInt(swe));

        databaseReference
                .child(className)
                .child(regNo)
                .child(semester)
                .setValue(marksMap)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Marks Added Successfully", Toast.LENGTH_SHORT).show();
                    clearFields();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void clearFields() {
        etDSA.setText("");
        etSWE.setText("");
    }
}