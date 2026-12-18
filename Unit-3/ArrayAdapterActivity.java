package com.mr.newproject;
import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
public class ArrayAdapterActivity extends Activity {
 @Override protected void onCreate(Bundle b) {
  super.onCreate(b); setContentView(R.layout.activity_array_adapter);
  Spinner spinner=findViewById(R.id.spinnerCity);
  String[] cities={"Rajkot","Ahmedabad","Mumbai","Delhi","Pune"};
  ArrayAdapter<String> adapter=new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,cities);
  adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
  spinner.setAdapter(adapter);
  spinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
   public void onItemSelected(android.widget.AdapterView<?> p, android.view.View v,int pos,long id) {
    Toast.makeText(ArrayAdapterActivity.this,"Selected: "+cities[pos],Toast.LENGTH_SHORT).show();
   }
   public void onNothingSelected(android.widget.AdapterView<?> p) {}
  });
 }
}
