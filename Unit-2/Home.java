package com.mr.newproject;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class Home extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        Button btnGreeting = findViewById(R.id.btnGreeting);
        Button btnLifecycle = findViewById(R.id.btnLifecycle);

        btnGreeting.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, MainActivity.class);
            intent.putExtra("user_name", "Aayush");
            startActivity(intent);
        });

        btnLifecycle.setOnClickListener(v -> {
            Intent intent = new Intent(Home.this, LifecycleActivity.class);
            startActivity(intent);
        });
    }
}
