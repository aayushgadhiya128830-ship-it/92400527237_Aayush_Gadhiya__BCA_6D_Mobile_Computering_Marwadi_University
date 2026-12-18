package com.mr.newproject;
import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
public class ListGridActivity extends Activity {
 @Override protected void onCreate(Bundle b) {
  super.onCreate(b); setContentView(R.layout.activity_list_grid);
  String[] fruits={"Apple","Banana","Cherry","Mango","Orange","Grapes"};
  ArrayAdapter<String> listAdapter=new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,fruits);
  ArrayAdapter<String> gridAdapter=new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,fruits);
  ListView list=findViewById(R.id.listView); GridView grid=findViewById(R.id.gridView);
  list.setAdapter(listAdapter); grid.setAdapter(gridAdapter);
  list.setOnItemClickListener((p,v,pos,id)->Toast.makeText(this,"List: "+fruits[pos],Toast.LENGTH_SHORT).show());
  grid.setOnItemClickListener((p,v,pos,id)->Toast.makeText(this,"Grid: "+fruits[pos],Toast.LENGTH_SHORT).show());
 }
}
