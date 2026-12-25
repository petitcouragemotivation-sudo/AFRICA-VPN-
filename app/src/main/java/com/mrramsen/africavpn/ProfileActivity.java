package com.mrramsen.africavpn;
import android.app.Activity;
import android.content.*;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;
public class ProfileActivity extends Activity {
    int BG=Color.rgb(3,11,29),CARD=Color.rgb(10,30,61),
        CYAN=Color.rgb(80,200,255),GREEN=Color.rgb(40,230,160),
        GREY=Color.rgb(160,175,200),YELLOW=Color.rgb(255,210,90);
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
    TextView icon(LinearLayout l,String s,int color){
        TextView t=new TextView(this);t.setText(s);t.setTextSize(28);
        t.setGravity(Gravity.CENTER);t.setBackground(bg(color,35));
        l.addView(t,new LinearLayout.LayoutParams(130,130));return t;
    }
    void setting(LinearLayout l,String emoji,String title,String desc,String key){
        SharedPreferences s=getSharedPreferences("cfg",0);
        LinearLayout r=row(l);
        icon(r,emoji,Color.rgb(15,55,105));
        LinearLayout m=new LinearLayout(this);m.setOrientation(1);m.setPadding(32,0,0,0);
        tv(m,title,18,Color.WHITE,true);
        tv(m,desc,15,GREY,false);
        r.addView(m,new LinearLayout.LayoutParams(0,-2,1));
        Switch sw=new Switch(this);
        sw.setChecked(s.getBoolean(key,true));
        sw.setOnCheckedChangeListener((v,checked)->
            s.edit().putBoolean(key,checked).apply());
        r.addView(sw);
    }
    void infoRow(LinearLayout l,String emoji,String title,String desc){
        LinearLayout r=row(l);
        icon(r,emoji,Color.rgb(15,55,105));
        LinearLayout m=new LinearLayout(this);m.setOrientation(1);m.setPadding(32,0,0,0);
        tv(m,title,18,Color.WHITE,true);
        tv(m,desc,15,GREY,false);
        r.addView(m,new LinearLayout.LayoutParams(0,-2,1));
    }
    protected void onCreate(Bundle b){
        super.onCreate(b);
        LinearLayout root=new LinearLayout(this);root.setOrientation(1);
        root.setBackgroundColor(BG);
        ScrollView sv=new ScrollView(this);
        LinearLayout l=new LinearLayout(this);l.setOrientation(1);
        l.setPadding(48,45,48,40);sv.addView(l);
        root.addView(sv,new LinearLayout.LayoutParams(-1,0,1));
        tv(l,"IDENTITY",13,CYAN,true);
        tv(l,"Profile",38,Color.WHITE,true);
        tv(l,"Your BLUE VPN workspace.",16,GREY,false);
        space(l,45);
        LinearLayout profile=card(l);LinearLayout pr=row(profile);
        icon(pr,"👤",CYAN);
        LinearLayout pl=new LinearLayout(this);pl.setOrientation(1);pl.setPadding(32,0,0,0);
        tv(pl,"Blue Boy",26,Color.WHITE,true);
        tv(pl,"Creator of BLUE VPN",16,GREY,false);
        pr.addView(pl,new LinearLayout.LayoutParams(0,-2,1));
        tv(pr,"🛡",30,CYAN,false);
        space(l,45);
        tv(l,"ALWAYS-ON READINESS",13,CYAN,true);
        space(l,20);
        LinearLayout ready=card(l);
        setting(ready,"⚡","Keep BLUE VPN active",
            "Prepare the app for an always-on connection.","always_on");
        space(ready,35);
        setting(ready,"🔄","Reconnect after interruption",
            "Restore the session when the network returns.","reconnect");
        space(l,30);
        LinearLayout warn=new LinearLayout(this);warn.setOrientation(1);
        warn.setPadding(42,38,42,38);
        warn.setBackground(bg(Color.rgb(55,42,8),45));l.addView(warn);
        LinearLayout wr=row(warn);
        tv(wr,"⚠  ",24,YELLOW,false);
        TextView wt=tv(wr,"These controls prepare your preferences. Android always-on VPN must be enabled in system settings after a native VPN tunnel is added.",15,YELLOW,false);
        wt.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));
        space(l,45);
        tv(l,"DEVICE SECURITY",13,CYAN,true);
        space(l,20);
        LinearLayout security=card(l);
        infoRow(security,"🔒","Private server details",
            "Stored only on this device.");
        space(security,35);
        infoRow(security,"🔑","Credential protection",
            "Secrets stay hidden in the server list.");
        space(l,50);
        TextView footer=tv(l,"BLUE VPN · CREATED BY BLUE BOY",13,GREY,true);
        footer.setGravity(Gravity.CENTER);
        LinearLayout nav=new LinearLayout(this);
        nav.setBackgroundColor(Color.rgb(4,14,35));nav.setPadding(0,20,0,20);
        String[] items={"⌂\nHome","▦\nServers","∿\nActivity","♙\nProfile"};
        for(int i=0;i<4;i++){
            TextView t=new TextView(this);t.setText(items[i]);t.setTextSize(15);
            t.setGravity(Gravity.CENTER);t.setTextColor(i==3?CYAN:GREY);
            int index=i;
            t.setOnClickListener(v->{
                if(index==0)finish();
                else if(index==1)startActivity(new Intent(this,ServersActivity.class));
                else if(index==2)startActivity(new Intent(this,ActivityActivity.class));
            });
            nav.addView(t,new LinearLayout.LayoutParams(0,-2,1));
        }
        root.addView(nav);setContentView(root);
    }
}
