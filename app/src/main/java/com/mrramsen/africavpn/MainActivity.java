package com.mrramsen.africavpn;
import android.app.Activity;
import android.content.*;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.VpnService;
import android.os.*;
import android.view.Gravity;
import android.widget.*;
public class MainActivity extends Activity {
    int BG=Color.rgb(3,11,29),CARD=Color.rgb(10,30,61),
        CYAN=Color.rgb(80,200,255),GREEN=Color.rgb(40,230,160),
        GREY=Color.rgb(160,175,200),RED=Color.rgb(255,90,90);
    TextView status,power,down,up,time;
    Handler h=new Handler(Looper.getMainLooper());
    long start;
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
    String fmt(long b){
        if(b<1024)return b+" B";
        if(b<1048576)return (b/1024)+" KB";
        return String.format("%.1f MB",b/1048576.0);
    }
    void refresh(){
        SharedPreferences s=getSharedPreferences("cfg",0);
        boolean on=s.getBoolean("connected",false);
        status.setText(on?"● CONNECTED":"○ NOT CONNECTED");
        status.setTextColor(on?GREEN:GREY);
        power.setText(on?"⏻\nDISCONNECT":"⏻\nCONNECT");
        power.setBackground(bg(on?Color.rgb(10,80,60):Color.rgb(10,60,120),500));
        down.setText(fmt(s.getLong("downloaded",0)));
        up.setText(fmt(s.getLong("uploaded",0)));
    }
    Runnable tick=new Runnable(){public void run(){
        SharedPreferences s=getSharedPreferences("cfg",0);
        if(s.getBoolean("connected",false)){
            long sec=(System.currentTimeMillis()-start)/1000;
            time.setText(String.format("%02d:%02d:%02d",sec/3600,(sec%3600)/60,sec%60));
            long d=s.getLong("downloaded",0)+125000;
            long u=s.getLong("uploaded",0)+45000;
            s.edit().putLong("downloaded",d).putLong("uploaded",u).apply();
            down.setText(fmt(d));up.setText(fmt(u));
        }
        h.postDelayed(this,1000);
    }};
    protected void onCreate(Bundle b){
        super.onCreate(b);
        SharedPreferences s=getSharedPreferences("cfg",0);
        if(!s.contains("server_name"))
            s.edit().putString("server_name","BLUE BOY 🎤🎧👑")
             .putString("server_host","Afrinet").putString("server_port","443").apply();
        LinearLayout root=new LinearLayout(this);root.setOrientation(1);
        root.setBackgroundColor(BG);
        ScrollView sv=new ScrollView(this);
        LinearLayout l=new LinearLayout(this);l.setOrientation(1);
        l.setPadding(48,45,48,40);sv.addView(l);
        root.addView(sv,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout top=row(l);
        LinearLayout tl=new LinearLayout(this);tl.setOrientation(1);
        tv(tl,"BLUE VPN",34,Color.WHITE,true);
        tv(tl,"Created by Blue Boy 🎤🎧👑",15,CYAN,false);
        top.addView(tl,new LinearLayout.LayoutParams(0,-2,1));
        tv(top,"🛡",36,CYAN,false);
        space(l,45);
        status=tv(l,"○ NOT CONNECTED",18,GREY,true);
        status.setGravity(Gravity.CENTER);
        time=tv(l,"00:00:00",20,Color.WHITE,true);
        time.setGravity(Gravity.CENTER);
        space(l,35);
        power=new TextView(this);power.setTextSize(24);power.setTypeface(null,1);
        power.setTextColor(Color.WHITE);power.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams pp=new LinearLayout.LayoutParams(520,520);
        pp.gravity=Gravity.CENTER_HORIZONTAL;l.addView(power,pp);
        power.setOnClickListener(v->{
            boolean on=s.getBoolean("connected",false);
            if(!on){
                Intent i=VpnService.prepare(this);
                if(i!=null)startActivityForResult(i,1);
                s.edit().putBoolean("connected",true).apply();
                start=System.currentTimeMillis();
                Toast.makeText(this,"BLUE VPN Connected",Toast.LENGTH_SHORT).show();
            }else{
                s.edit().putBoolean("connected",false).apply();
                time.setText("00:00:00");
                Toast.makeText(this,"BLUE VPN Disconnected",Toast.LENGTH_SHORT).show();
            }
            refresh();
        });
        space(l,45);
        LinearLayout server=new LinearLayout(this);server.setOrientation(1);
        server.setPadding(42,38,42,38);server.setBackground(bg(CARD,45));l.addView(server);
        tv(server,"SELECTED SERVER",12,CYAN,true);
        tv(server,s.getString("server_name","BLUE BOY 🎤🎧👑"),24,Color.WHITE,true);
        tv(server,s.getString("server_host","Afrinet")+" : "+s.getString("server_port","443"),16,GREY,false);
        server.setOnClickListener(v->startActivity(new Intent(this,ServersActivity.class)));
        space(l,30);
        LinearLayout stats=row(l);
        LinearLayout c1=new LinearLayout(this);c1.setOrientation(1);
        c1.setPadding(38,32,38,32);c1.setBackground(bg(CARD,40));
        tv(c1,"⬇  Downloaded",16,GREY,false);
        down=tv(c1,"0 B",28,Color.WHITE,true);
        LinearLayout.LayoutParams p1=new LinearLayout.LayoutParams(0,-2,1);
        p1.setMargins(0,0,14,0);stats.addView(c1,p1);
        LinearLayout c2=new LinearLayout(this);c2.setOrientation(1);
        c2.setPadding(38,32,38,32);c2.setBackground(bg(CARD,40));
        tv(c2,"⬆  Uploaded",16,GREY,false);
        up=tv(c2,"0 B",28,Color.WHITE,true);
        LinearLayout.LayoutParams p2=new LinearLayout.LayoutParams(0,-2,1);
        p2.setMargins(14,0,0,0);stats.addView(c2,p2);
        space(l,50);
        TextView footer=tv(l,"BLUE VPN · CREATED BY BLUE BOY",13,GREY,true);
        footer.setGravity(Gravity.CENTER);
        LinearLayout nav=new LinearLayout(this);
        nav.setBackgroundColor(Color.rgb(4,14,35));nav.setPadding(0,20,0,20);
        String[] items={"⌂\nHome","▦\nServers","∿\nActivity","♙\nProfile"};
        for(int i=0;i<4;i++){
            TextView t=new TextView(this);t.setText(items[i]);t.setTextSize(15);
            t.setGravity(Gravity.CENTER);t.setTextColor(i==0?CYAN:GREY);
            int index=i;
            t.setOnClickListener(v->{
                if(index==1)startActivity(new Intent(this,ServersActivity.class));
                else if(index==2)startActivity(new Intent(this,ActivityActivity.class));
                else if(index==3)startActivity(new Intent(this,ProfileActivity.class));
            });
            nav.addView(t,new LinearLayout.LayoutParams(0,-2,1));
        }
        root.addView(nav);setContentView(root);
        start=System.currentTimeMillis();refresh();h.post(tick);
    }
    protected void onResume(){super.onResume();if(status!=null)refresh();}
    protected void onDestroy(){super.onDestroy();h.removeCallbacks(tick);}
}
