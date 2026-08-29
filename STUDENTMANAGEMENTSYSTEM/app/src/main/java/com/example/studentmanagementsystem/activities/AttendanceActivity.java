package com.example.studentmanagementsystem.activities;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;
import com.example.studentmanagementsystem.R;

import java.util.HashMap;

public class AttendanceActivity extends AppCompatActivity {

    EditText studentId, date, status;
    Button saveBtn;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);

        db = FirebaseFirestore.getInstance();

        studentId = findViewById(R.id.studentId);
        date = findViewById(R.id.date);
        status = findViewById(R.id.status);
        saveBtn = findViewById(R.id.saveBtn);

        saveBtn.setOnClickListener(v -> {
            HashMap<String, Object> map = new HashMap<>();
            map.put("studentId", studentId.getText().toString());
            map.put("date", date.getText().toString());
            map.put("status", status.getText().toString());

            db.collection("attendance").add(map);
        });
    }
}
