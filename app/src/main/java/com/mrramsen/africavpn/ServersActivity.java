package com.mrramsen.africavpn;
import android.app.Activity;
import android.content.*;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;
public class ServersActivity extends Activity {
 int BG=Color.rgb(3,11,29),CARD=Color.rgb(10,30,61),CYAN=Color.rgb(80,200,255),GREEN=Color.rgb(40,230,160),GREY=Color.rgb(160,175,200);
 GradientDrawable bg(int c,int r){GradientDrawable g=new GradientDrawable();g.setColor(c);g.setCornerRadius(r);g.setStroke(2,Color.rgb(25,60,110));return g;}
 TextView tv(LinearLayout l,String s,int z,int c,boolean b){TextView t=new TextView(this);t.setText(s);t.setTextSize(z);t.setTextColor(c);if(b)t.setTypeface(null,1);l.addView(t);return t;}
 void space(LinearLayout l,int x){l.addView(new Space(this),new LinearLayout.LayoutParams(-1,x));}
 EditText field(LinearLayout l,String hint,String value){
  EditText e=new EditText(this);e.setHint(hint);e.setText(value);
  e.setTextColor(Color.WHITE);e.setHintTextColor(GREY);e.setTextSize(17);
  e.setPadding(35,25,35,25);e.setBackground(bg(Color.rgb(6,20,45),35));
  l.addView(e,new LinearLayout.LayoutParams(-1,-2));space(l,20);return e;
 }
 protected void onCreate(Bundle b){
  super.onCreate(b);
  SharedPreferences s=getSharedPreferences("cfg",0);
  LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(BG);
  ScrollView sv=new ScrollView(this);
  LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(48,45,48,40);
  sv.addView(l);root.addView(sv,new LinearLayout.LayoutParams(-1,0,1));
  tv(l,"YOUR SERVERS",13,CYAN,true);
  tv(l,"Servers",38,Color.WHITE,true);
  tv(l,"Choose or add your BLUE VPN profile.",16,GREY,false);
  space(l,40);
  LinearLayout card=new LinearLayout(this);card.setOrientation(1);
  card.setPadding(42,38,42,38);card.setBackground(bg(CARD,45));l.addView(card);
  tv(card,"● SELECTED",13,GREEN,true);
  tv(card,s.getString("server_name","BLUE BOY 🎤🎧👑"),25,Color.WHITE,true);
  tv(card,s.getString("server_host","Afrinet")+" : "+s.getString("server_port","443"),16,GREY,false);
  space(l,35);
  tv(l,"ADD / EDIT PROFILE",13,CYAN,true);space(l,20);
  EditText name=field(l,"Profile name",s.getString("server_name","BLUE BOY 🎤🎧👑"));
  EditText host=field(l,"Host / IP",s.getString("server_host","Afrinet"));
  EditText port=field(l,"Port",s.getString("server_port","443"));
  EditText user=field(l,"Username",s.getString("server_user",""));
  EditText pass=field(l,"Password",s.getString("server_pass",""));
  pass.setInputType(129);
  Button save=new Button(this);save.setText("SAVE PROFILE");
  save.setTextColor(Color.WHITE);save.setTypeface(null,1);
  save.setBackground(bg(Color.rgb(10,90,180),40));l.addView(save);
  save.setOnClickListener(v->{
   s.edit().putString("server_name",name.getText().toString())
    .putString("server_host",host.getText().toString())
    .putString("server_port",port.getText().toString())
    .putString("server_user",user.getText().toString())
    .putString("server_pass",pass.getText().toString()).apply();
   Toast.makeText(this,"Profile saved",Toast.LENGTH_SHORT).show();
   recreate();
  });
  space(l,25);
  Button remove=new Button(this);remove.setText("REMOVE PROFILE");
  remove.setTextColor(Color.WHITE);remove.setBackground(bg(Color.rgb(120,35,45),40));
  l.addView(remove);
  remove.setOnClickListener(v->{
   s.edit().putString("server_name","BLUE BOY 🎤🎧👑")
    .putString("server_host","Afrinet").putString("server_port","443")
    .putString("server_user","").putString("server_pass","").apply();
   Toast.makeText(this,"Profile removed",Toast.LENGTH_SHORT).show();
   recreate();
  });
  space(l,45);
  TextView f=tv(l,"BLUE VPN · CREATED BY BLUE BOY",13,GREY,true);f.setGravity(Gravity.CENTER);
  LinearLayout nav=new LinearLayout(this);
  nav.setBackgroundColor(Color.rgb(4,14,35));nav.setPadding(0,20,0,20);
  String[] items={"⌂\nHome","▦\nServers","∿\nActivity","♙\nProfile"};
  for(int i=0;i<4;i++){
   TextView t=new TextView(this);t.setText(items[i]);t.setTextSize(15);
   t.setGravity(Gravity.CENTER);t.setTextColor(i==1?CYAN:GREY);
   int index=i;
   t.setOnClickListener(v->{
    if(index==0)finish();
    else if(index==2)startActivity(new Intent(this,ActivityActivity.class));
    else if(index==3)startActivity(new Intent(this,ProfileActivity.class));
   });
   nav.addView(t,new LinearLayout.LayoutParams(0,-2,1));
  }
  root.addView(nav);setContentView(root);
 }
}
