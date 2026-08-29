package com.example.studentmanagementsystem.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.studentmanagementsystem.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;

public class ViewResultActivity extends AppCompatActivity {

    EditText etYear, etSemester;
    Button btnView;
    TextView tvResult;

    DatabaseReference databaseReference;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_result);

        etYear = findViewById(R.id.etYear);
        etSemester = findViewById(R.id.etSemester);
        btnView = findViewById(R.id.btnView);
        tvResult = findViewById(R.id.tvResult);

        auth = FirebaseAuth.getInstance();

        btnView.setOnClickListener(v -> getResult());
    }

    private void getResult() {

        String year = etYear.getText().toString().trim();
        String semester = etSemester.getText().toString().trim();

        if (TextUtils.isEmpty(year) || TextUtils.isEmpty(semester)) {
            Toast.makeText(this, "Enter all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String uid = auth.getCurrentUser().getUid();

        databaseReference = FirebaseDatabase.getInstance()
                .getReference("Marks")
                .child(year)
                .child(uid)   // 🔥 using UID as Reg No
                .child(semester);

        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                if (snapshot.exists()) {

                    String dsa = snapshot.child("DSA").getValue().toString();
                    String swe = snapshot.child("SWE").getValue().toString();

                    String result = "DSA: " + dsa + "\nSWE: " + swe;

                    tvResult.setText(result);

                } else {
                    tvResult.setText("No Result Found");
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {

            }
        });
    }
}