package com.example.studentmanagementsystem.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;
import com.example.studentmanagementsystem.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MarkAttendanceActivity extends AppCompatActivity {

    ListView studentList;
    FirebaseFirestore db;

    ArrayList<String> names = new ArrayList<>();
    ArrayList<String> ids = new ArrayList<>();
    ArrayList<Boolean> attendance = new ArrayList<>();

    String selectedClass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mark_attendance);

        studentList = findViewById(R.id.studentList);
        db = FirebaseFirestore.getInstance();

        selectedClass = getIntent().getStringExtra("class");

        loadStudents();
    }

    private void loadStudents() {

        db.collection("users")
                .whereEqualTo("class", selectedClass)
                .whereEqualTo("role", "student")
                .get()
                .addOnSuccessListener(query -> {

                    for (var doc : query.getDocuments()) {
                        names.add(doc.getString("name"));
                        ids.add(doc.getId());
                        attendance.add(true); // default present
                    }

                    studentList.setAdapter(new BaseAdapter() {
                        @Override
                        public int getCount() {
                            return names.size();
                        }

                        @Override
                        public Object getItem(int i) {
                            return null;
                        }

                        @Override
                        public long getItemId(int i) {
                            return 0;
                        }

                        @Override
                        public View getView(int i, View view, ViewGroup parent) {

                            LinearLayout layout = new LinearLayout(getApplicationContext());
                            layout.setOrientation(LinearLayout.HORIZONTAL);
                            layout.setPadding(20,20,20,20);

                            TextView name = new TextView(getApplicationContext());
                            name.setText(names.get(i));
                            name.setTextSize(18);

                            Switch toggle = new Switch(getApplicationContext());
                            toggle.setChecked(true);

                            toggle.setOnCheckedChangeListener((b, isChecked) ->
                                    attendance.set(i, isChecked));

                            Button save = new Button(getApplicationContext());
                            save.setText("Save");

                            save.setOnClickListener(v -> {
                                Map<String, Object> data = new HashMap<>();
                                data.put("name", names.get(i));
                                data.put("status", attendance.get(i) ? "present" : "absent");
                                data.put("class", selectedClass);
                                data.put("date", System.currentTimeMillis());

                                db.collection("attendance").add(data);
                                Toast.makeText(getApplicationContext(), "Saved", Toast.LENGTH_SHORT).show();
                            });

                            layout.addView(name);
                            layout.addView(toggle);
                            layout.addView(save);

                            return layout;
                        }
                    });
                });
    }
}