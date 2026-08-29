package com.example.studentmanagementsystem.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studentmanagementsystem.R;
import com.example.studentmanagementsystem.adapters.StudentAdapter;
import com.example.studentmanagementsystem.models.StudentModel; // ✅ CORRECT IMPORT
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class AdminStudentsActivity extends AppCompatActivity {

    Spinner yearSpinner;
    RecyclerView recyclerView;

    FirebaseFirestore db;
    ArrayList<StudentModel> studentList; // ✅ FIXED
    StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_students);

        yearSpinner = findViewById(R.id.yearSpinner);
        recyclerView = findViewById(R.id.recyclerView);

        db = FirebaseFirestore.getInstance();
        studentList = new ArrayList<>();

        adapter = new StudentAdapter(this, studentList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        String[] years = {"1st Year", "2nd Year", "3rd Year", "4th Year"};

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, years);

        yearSpinner.setAdapter(spinnerAdapter);

        yearSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                loadStudents(years[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void loadStudents(String year) {

        studentList.clear();

        db.collection("students")
                .whereEqualTo("year", year)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {

                        StudentModel student = doc.toObject(StudentModel.class);
                        studentList.add(student);
                    }

                    adapter.notifyDataSetChanged();
                });
    }
}