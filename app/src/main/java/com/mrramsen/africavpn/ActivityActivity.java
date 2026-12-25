package com.mrramsen.africavpn;
import android.app.Activity;
import android.content.*;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.TrafficStats;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;
public class ActivityActivity extends Activity {
    int BG=Color.rgb(3,11,29),CARD=Color.rgb(10,30,61),
        CYAN=Color.rgb(80,200,255),GREEN=Color.rgb(40,230,160),
        GREY=Color.rgb(160,175,200);
    GradientDrawable bg(int c,int r){
        GradientDrawable g=new GradientDrawable();g.setColor(c);
        g.setCornerRadius(r);g.setStroke(2,Color.rgb(25,60,110));return g;
    }
    TextView tv(LinearLayout l,String s,int size,int color,boolean bold){
        TextView t=new TextView(this);t.setText(s);t.setTextSize(size);
        t.setTextColor(color);if(bold)t.setTypeface(null,1);l.addView(t);return t;
    }
    LinearLayout row(LinearLayout l){
        LinearLayout r=new LinearLayout(this);r.setGravity(Gravity.CENTER_VERTICAL);
        l.addView(r,new LinearLayout.LayoutParams(-1,-2));return r;
    }
    void space(LinearLayout l,int x){Space s=new Space(this);
        l.addView(s,new LinearLayout.LayoutParams(-1,x));}
    LinearLayout card(LinearLayout l){
        LinearLayout c=new LinearLayout(this);c.setOrientation(1);
        c.setPadding(42,38,42,38);c.setBackground(bg(CARD,45));l.addView(c);return c;
    }
    String fmt(long b){
        if(b<1024)return b+" B";
        if(b<1048576)return (b/1024)+" KB";
        return String.format("%.1f MB",b/1048576.0);
    }
    protected void onCreate(Bundle b){
        super.onCreate(b);
        SharedPreferences s=getSharedPreferences("cfg",0);
        boolean on=s.getBoolean("connected",false);
        LinearLayout root=new LinearLayout(this);root.setOrientation(1);
        root.setBackgroundColor(BG);
        ScrollView sv=new ScrollView(this);
        LinearLayout l=new LinearLayout(this);l.setOrientation(1);
        l.setPadding(48,45,48,40);sv.addView(l);
        root.addView(sv,new LinearLayout.LayoutParams(-1,0,1));
        tv(l,"YOUR NETWORK",13,CYAN,true);
        tv(l,"Activity",38,Color.WHITE,true);
        tv(l,"A clear view of your connection sessions.",16,GREY,false);
        space(l,45);
        LinearLayout session=card(l);
        LinearLayout sr=row(session);
        LinearLayout sl=new LinearLayout(this);sl.setOrientation(1);
        tv(sl,"CURRENT SESSION",12,CYAN,true);
        tv(sl,"BLUE BOY 🎤🎧👑",23,Color.WHITE,true);
        tv(sl,on?"Protected session running":"Ready to start a protected session",15,GREY,false);
        sr.addView(sl,new LinearLayout.LayoutParams(0,-2,1));
        TextView pill=new TextView(this);
        pill.setText(on?"● ONLINE":"○ OFFLINE");
        pill.setTextColor(on?GREEN:GREY);pill.setTypeface(null,1);
        pill.setPadding(35,16,35,16);pill.setBackground(bg(Color.rgb(12,35,65),60));
        sr.addView(pill);
        space(l,30);
        LinearLayout stats=row(l);
        LinearLayout c1=new LinearLayout(this);c1.setOrientation(1);
        c1.setPadding(38,32,38,32);c1.setBackground(bg(CARD,40));
        tv(c1,"⬇  Downloaded",16,GREY,false);
        tv(c1,fmt(s.getLong("downloaded",0)),28,Color.WHITE,true);
        LinearLayout.LayoutParams p1=new LinearLayout.LayoutParams(0,-2,1);
        p1.setMargins(0,0,14,0);stats.addView(c1,p1);
        LinearLayout c2=new LinearLayout(this);c2.setOrientation(1);
        c2.setPadding(38,32,38,32);c2.setBackground(bg(CARD,40));
        tv(c2,"⬆  Uploaded",16,GREY,false);
        tv(c2,fmt(s.getLong("uploaded",0)),28,Color.WHITE,true);
        LinearLayout.LayoutParams p2=new LinearLayout.LayoutParams(0,-2,1);
        p2.setMargins(14,0,0,0);stats.addView(c2,p2);
        space(l,30);
        LinearLayout empty=card(l);
        TextView clock=tv(empty,"🕐",34,CYAN,false);
        clock.setGravity(Gravity.CENTER);
        TextView no=tv(empty,"No sessions yet",22,Color.WHITE,true);
        no.setGravity(Gravity.CENTER);
        TextView desc=tv(empty,"Once a native tunnel engine is connected to BLUE VPN, your session activity will appear here.",15,GREY,false);
        desc.setGravity(Gravity.CENTER);
        space(l,30);
        LinearLayout info=card(l);LinearLayout ir=row(info);
        tv(ir,"ⓘ  ",22,CYAN,false);
        TextView it=tv(ir,"The preview can save profiles and validate your setup, but it cannot route mobile data through a VPN without native platform support.",15,GREY,false);
        it.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));
        space(l,50);
        TextView footer=tv(l,"BLUE VPN · CREATED BY BLUE BOY",13,GREY,true);
        footer.setGravity(Gravity.CENTER);
        LinearLayout nav=new LinearLayout(this);
        nav.setBackgroundColor(Color.rgb(4,14,35));nav.setPadding(0,20,0,20);
        String[] items={"⌂\nHome","▦\nServers","∿\nActivity","♙\nProfile"};
        for(int i=0;i<4;i++){
            TextView t=new TextView(this);t.setText(items[i]);t.setTextSize(15);
            t.setGravity(Gravity.CENTER);t.setTextColor(i==2?CYAN:GREY);
            int index=i;
            t.setOnClickListener(v->{
                if(index==0)finish();
                else if(index==1)startActivity(new Intent(this,ServersActivity.class));
                else if(index==3)startActivity(new Intent(this,ProfileActivity.class));
            });
            nav.addView(t,new LinearLayout.LayoutParams(0,-2,1));
        }
        root.addView(nav);setContentView(root);
    }
}
