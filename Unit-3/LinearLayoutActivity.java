package com.mr.newproject;
import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
public class LinearLayoutActivity extends Activity {
 @Override protected void onCreate(Bundle b) {
  super.onCreate(b); setContentView(R.layout.activity_linear_layout);
  EditText user=findViewById(R.id.etUser), pass=findViewById(R.id.etPass);
  Button login=findViewById(R.id.btnLogin);
  login.setOnClickListener(v -> Toast.makeText(this,
   "Username: "+user.getText()+" | Password entered", Toast.LENGTH_SHORT).show());
 }
}
