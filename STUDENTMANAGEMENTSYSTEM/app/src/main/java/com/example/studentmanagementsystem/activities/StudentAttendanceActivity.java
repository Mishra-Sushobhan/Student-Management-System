package com.example.studentmanagementsystem.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.example.studentmanagementsystem.R;

public class StudentAttendanceActivity extends AppCompatActivity {

    TextView attendanceText;
    FirebaseFirestore db;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_attendance);

        attendanceText = findViewById(R.id.attendanceText);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        String uid = auth.getCurrentUser().getUid();

        db.collection("attendance")
                .whereEqualTo("studentId", uid)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    StringBuilder data = new StringBuilder();

                    for (var doc : queryDocumentSnapshots) {
                        data.append("Date: ").append(doc.getString("date"))
                                .append("\nStatus: ").append(doc.getString("status"))
                                .append("\n\n");
                    }

                    attendanceText.setText(data.toString());
                });
    }
}