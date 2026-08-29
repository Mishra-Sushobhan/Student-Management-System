package com.example.studentmanagementsystem.activities;

import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.studentmanagementsystem.R;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class NotificationActivity extends AppCompatActivity {

    Spinner spinnerClass;
    EditText etMessage;
    Button btnSend;

    DatabaseReference databaseReference;

    String[] classes = {"1st Year", "2nd Year", "3rd Year"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        spinnerClass = findViewById(R.id.spinnerClass);
        etMessage = findViewById(R.id.etMessage);
        btnSend = findViewById(R.id.btnSend);

        databaseReference = FirebaseDatabase.getInstance().getReference("Notifications");

        // 🔹 Spinner Setup
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                classes
        );
        spinnerClass.setAdapter(adapter);

        // 🔹 Send Button
        btnSend.setOnClickListener(v -> sendNotification());
    }

    private void sendNotification() {

        String selectedClass = spinnerClass.getSelectedItem().toString();
        String message = etMessage.getText().toString().trim();

        if (message.isEmpty()) {
            Toast.makeText(this, "Enter message", Toast.LENGTH_SHORT).show();
            return;
        }

        String id = databaseReference.child(selectedClass).push().getKey();

        HashMap<String, Object> map = new HashMap<>();
        map.put("message", message);
        map.put("timestamp", System.currentTimeMillis());

        databaseReference
                .child(selectedClass)
                .child(id)
                .setValue(map)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Notification Sent", Toast.LENGTH_SHORT).show();
                    etMessage.setText("");
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}