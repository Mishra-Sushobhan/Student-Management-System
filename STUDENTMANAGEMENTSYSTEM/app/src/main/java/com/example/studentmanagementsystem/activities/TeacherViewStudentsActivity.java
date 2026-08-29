package com.example.studentmanagementsystem.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;

import com.example.studentmanagementsystem.R;
import com.example.studentmanagementsystem.adapters.StudentAdapter;
import com.example.studentmanagementsystem.models.StudentModel;
import com.google.firebase.firestore.*;

import java.util.*;

public class TeacherViewStudentsActivity extends AppCompatActivity {

    Spinner yearSpinner;
    RecyclerView recyclerView;

    FirebaseFirestore db;

    List<StudentModel> studentList;
    StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_view_students);

        yearSpinner = findViewById(R.id.yearSpinner);
        recyclerView = findViewById(R.id.studentRecycler);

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
            public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
                loadStudents(years[pos]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void loadStudents(String year) {

        db.collection("students")
                .whereEqualTo("year", year)
                .get()
                .addOnSuccessListener(query -> {

                    studentList.clear();

                    for (DocumentSnapshot doc : query) {
                        StudentModel s = doc.toObject(StudentModel.class);
                        studentList.add(s);
                    }

                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}