package com.example.studentmanagementsystem.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.studentmanagementsystem.R;
import com.google.firebase.database.*;

import java.util.ArrayList;

public class StudentNotificationActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<String> notificationList;
    ArrayAdapter<String> adapter;

    DatabaseReference databaseReference;

    String studentYear = "1st_Year"; // 🔥 later make dynamic

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_notification);

        listView = findViewById(R.id.listView);

        notificationList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                notificationList);

        listView.setAdapter(adapter);

        databaseReference = FirebaseDatabase.getInstance()
                .getReference("Notifications")
                .child(studentYear);

        loadNotifications();
    }

    private void loadNotifications() {

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                notificationList.clear();

                for (DataSnapshot data : snapshot.getChildren()) {
                    String msg = data.child("message").getValue(String.class);
                    notificationList.add(msg);
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {

            }
        });
    }
}