package com.example.studentmanagementsystem.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.studentmanagementsystem.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;

public class ViewAttendanceActivity extends AppCompatActivity {

    EditText etYear, etSemester, etSubject;
    Button btnView;
    TextView tvAttendance;

    FirebaseAuth auth;
    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_attendance);

        etYear = findViewById(R.id.etYear);
        etSemester = findViewById(R.id.etSemester);
        etSubject = findViewById(R.id.etSubject);
        btnView = findViewById(R.id.btnView);
        tvAttendance = findViewById(R.id.tvAttendance);

        auth = FirebaseAuth.getInstance();

        btnView.setOnClickListener(v -> getAttendance());
    }

    private void getAttendance() {

        String year = etYear.getText().toString().trim();
        String semester = etSemester.getText().toString().trim();
        String subject = etSubject.getText().toString().trim();

        if (TextUtils.isEmpty(year) || TextUtils.isEmpty(semester) || TextUtils.isEmpty(subject)) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String uid = auth.getCurrentUser().getUid();

        databaseReference = FirebaseDatabase.getInstance()
                .getReference("Attendance")
                .child(year)
                .child(semester)
                .child(subject)
                .child(uid);

        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                if (snapshot.exists()) {

                    StringBuilder result = new StringBuilder();

                    int present = 0, total = 0;

                    for (DataSnapshot data : snapshot.getChildren()) {
                        String date = data.getKey();
                        String status = data.getValue(String.class);

                        result.append(date).append(" : ").append(status).append("\n");

                        total++;
                        if ("Present".equalsIgnoreCase(status)) {
                            present++;
                        }
                    }

                    int percentage = (present * 100) / total;

                    result.append("\nTotal: ").append(total)
                            .append("\nPresent: ").append(present)
                            .append("\nPercentage: ").append(percentage).append("%");

                    tvAttendance.setText(result.toString());

                } else {
                    tvAttendance.setText("No Attendance Found");
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {

            }
        });
    }
}