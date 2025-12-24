package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash); // Make sure you have activity_splash.xml layout

        // Use a Handler to delay the transition to the next screen
        new Handler().postDelayed(() -> {
            // Intent to navigate to the LoginActivity after the splash screen
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();  // Close this activity
        }, 2000);  // 2-second delay
    }
}
