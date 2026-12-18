package com.mr.newproject;
import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
public class ConstraintLayoutActivity extends Activity {
 @Override protected void onCreate(Bundle b) {
  super.onCreate(b); setContentView(R.layout.activity_constraint_layout);
  EditText name=findViewById(R.id.etName); TextView title=findViewById(R.id.txtTitle);
  findViewById(R.id.btnGreet).setOnClickListener(v -> {
   String value=name.getText().toString().trim();
   title.setText(value.isEmpty() ? "Please enter your name" : "Hello, "+value+"!");
  });
 }
}
