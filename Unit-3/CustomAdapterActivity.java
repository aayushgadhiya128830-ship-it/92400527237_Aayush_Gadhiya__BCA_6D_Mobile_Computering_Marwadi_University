package com.mr.newproject;
import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
public class CustomAdapterActivity extends Activity {
 @Override protected void onCreate(Bundle b) {
  super.onCreate(b); setContentView(R.layout.activity_custom_adapter);
  String[] names={"Aayush","Vivan","Jatasya","Aarav","Diya"};
  int[] icons={android.R.drawable.ic_menu_myplaces,android.R.drawable.ic_menu_compass,
   android.R.drawable.ic_menu_camera,android.R.drawable.ic_menu_gallery,android.R.drawable.ic_menu_info_details};
  ((ListView)findViewById(R.id.listStudents)).setAdapter(new StudentAdapter(names,icons));
 }
 private class StudentAdapter extends BaseAdapter {
  final String[] names; final int[] icons;
  StudentAdapter(String[] n,int[] i){names=n;icons=i;}
  public int getCount(){return names.length;}
  public Object getItem(int p){return names[p];}
  public long getItemId(int p){return p;}
  public android.view.View getView(int p,android.view.View recycled,android.view.ViewGroup parent){
   LinearLayout row;
   if(recycled instanceof LinearLayout){row=(LinearLayout)recycled;}
   else {
    row=new LinearLayout(CustomAdapterActivity.this); row.setGravity(android.view.Gravity.CENTER_VERTICAL); row.setPadding(12,12,12,12);
    ImageView image=new ImageView(CustomAdapterActivity.this); image.setId(1); image.setLayoutParams(new LinearLayout.LayoutParams(56,56)); row.addView(image);
    TextView text=new TextView(CustomAdapterActivity.this); text.setId(2); text.setTextSize(18); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-2,-2); lp.leftMargin=20; row.addView(text,lp);
   }
   ((ImageView)row.findViewById(1)).setImageResource(icons[p]);
   ((TextView)row.findViewById(2)).setText(names[p]);
   return row;
  }
 }
}
