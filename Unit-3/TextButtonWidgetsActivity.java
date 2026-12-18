package com.mr.newproject;
import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
public class TextButtonWidgetsActivity extends Activity {
 @Override protected void onCreate(Bundle b) {
  super.onCreate(b); setContentView(R.layout.activity_text_button_widgets);
  EditText name=findViewById(R.id.etName); TextView title=findViewById(R.id.txtTitle);
  Button greet=findViewById(R.id.btnGreet); ImageButton star=findViewById(R.id.btnStar);
  ToggleButton toggle=findViewById(R.id.tglMode);
  greet.setOnClickListener(v->{String n=name.getText().toString().trim(); title.setText(n.isEmpty()?"Enter your name":"Hello, "+n);});
  star.setOnClickListener(v->Toast.makeText(this,"Starred!",Toast.LENGTH_SHORT).show());
  toggle.setOnCheckedChangeListener((button,on)->Toast.makeText(this,"Mode: "+(on?"ON":"OFF"),Toast.LENGTH_SHORT).show());
 }
}
