package com.example.studentmanagementsystem.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.studentmanagementsystem.R;

public class SelectClassActivity extends AppCompatActivity {

    ListView classList;

    String[] classes = {
            "3rd yr cse",
            "2nd yr cse",
            "1st yr cse"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_class);

        classList = findViewById(R.id.classList);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, classes);

        classList.setAdapter(adapter);

        classList.setOnItemClickListener((parent, view, position, id) -> {
            String selectedClass = classes[position];

            Intent intent = new Intent(this, MarkAttendanceActivity.class);
            intent.putExtra("class", selectedClass);
            startActivity(intent);
        });
    }
}