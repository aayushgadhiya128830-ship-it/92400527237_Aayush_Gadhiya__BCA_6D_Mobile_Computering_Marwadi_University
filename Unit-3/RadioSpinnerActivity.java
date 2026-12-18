package com.mr.newproject;
import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
public class RadioSpinnerActivity extends Activity {
 @Override protected void onCreate(Bundle b) {
  super.onCreate(b); setContentView(R.layout.activity_radio_spinner);
  RadioGroup group=findViewById(R.id.rgGender); Spinner spinner=findViewById(R.id.spinnerCity);
  String[] cities={"Rajkot","Ahmedabad","Mumbai","Delhi"};
  ArrayAdapter<String> adapter=new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,cities);
  adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); spinner.setAdapter(adapter);
  findViewById(R.id.btnSubmit).setOnClickListener(v->{
   int id=group.getCheckedRadioButtonId();
   if(id==-1){Toast.makeText(this,"Select a gender",Toast.LENGTH_SHORT).show();return;}
   RadioButton selected=findViewById(id);
   Toast.makeText(this,"Gender: "+selected.getText()+", City: "+spinner.getSelectedItem(),Toast.LENGTH_LONG).show();
  });
 }
}
