package com.mr.newproject;
import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
public class RelativeLayoutActivity extends Activity {
 @Override protected void onCreate(Bundle b) {
  super.onCreate(b); setContentView(R.layout.activity_relative_layout);
  Button follow=findViewById(R.id.btnFollow);
  follow.setOnClickListener(v -> { follow.setText("Following"); Toast.makeText(this,"Following Aayush",Toast.LENGTH_SHORT).show(); });
 }
}
