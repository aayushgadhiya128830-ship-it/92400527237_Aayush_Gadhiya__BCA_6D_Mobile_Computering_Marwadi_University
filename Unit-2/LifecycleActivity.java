package com.mr.newproject;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

public class LifecycleActivity extends Activity {

    private static final String TAG = "UNIT2_LIFECYCLE";
    private TextView txtLifecycle;

    private void showState(String state) {
        Log.d(TAG, state);
        if (txtLifecycle != null) {
            txtLifecycle.setText(state);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lifecycle);
        txtLifecycle = findViewById(R.id.txtLifecycle);
        showState("onCreate()");
    }

    @Override
    protected void onStart() {
        super.onStart();
        showState("onStart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        showState("onResume()");
    }

    @Override
    protected void onPause() {
        showState("onPause()");
        super.onPause();
    }

    @Override
    protected void onStop() {
        showState("onStop()");
        super.onStop();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        showState("onRestart()");
    }

    @Override
    protected void onDestroy() {
        showState("onDestroy()");
        super.onDestroy();
    }
}
