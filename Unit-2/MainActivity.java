package com.mr.newproject;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView txtHello = findViewById(R.id.txtHello);
        Button btnGreet = findViewById(R.id.btnGreet);

        String userName = getIntent().getStringExtra("user_name");
        if (userName == null || userName.trim().isEmpty()) {
            userName = "Student";
        }

        final String greetingName = userName;
        txtHello.setText("Welcome to Android, " + greetingName + "!");

        btnGreet.setOnClickListener(v ->
                txtHello.setText("Hello, " + greetingName + "! Welcome to Android."));
    }
}
