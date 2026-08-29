package com.example.studentmanagementsystem;

import android.os.Bundle;
import android.content.Intent;
import com.example.studentmanagementsystem.activities.LoginActivity;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        startActivity(new Intent(this, LoginActivity.class));
        finish();

    }
}