package com.mrramsen.africavpn;
import android.app.*;
import android.content.*;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;
public class ServersActivity extends Activity {
    int BG=Color.rgb(3,11,29),CARD=Color.rgb(10,30,61),
        CYAN=Color.rgb(80,200,255),GREEN=Color.rgb(40,230,160),
        GREY=Color.rgb(160,175,200);
    String[] types={"JSON","Shadowsocks","SOCKS","HTTP","V2Ray","VMess",
        "VLESS","Trojan","SSH","WireGuard","Hysteria2","PingTunnel",
        "Chain","DNSTT","MasterDNS","vless"};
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
    protected void onCreate(Bundle b){
        super.onCreate(b);
        SharedPreferences s=getSharedPreferences("cfg",0);
        LinearLayout root=new LinearLayout(this);root.setOrientation(1);
        root.setBackgroundColor(BG);
        ScrollView sv=new ScrollView(this);
        LinearLayout l=new LinearLayout(this);l.setOrientation(1);
        l.setPadding(48,45,48,40);sv.addView(l);
        root.addView(sv,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout head=row(l);
        LinearLayout ht=new LinearLayout(this);ht.setOrientation(1);
        tv(ht,"PRIVATE CONNECTIONS",13,CYAN,true);
        tv(ht,"Your servers",38,Color.WHITE,true);
        tv(ht,"Choose where BLUE VPN should connect.",16,GREY,false);
        head.addView(ht,new LinearLayout.LayoutParams(0,-2,1));
        TextView plus=icon(head,"⊕",CYAN);plus.setTextColor(Color.BLACK);
        plus.setOnClickListener(v->chooseType());
        space(l,45);
        LinearLayout saved=card(l);LinearLayout sr=row(saved);
        icon(sr,"🔒",Color.rgb(15,55,105));
        LinearLayout sl=new LinearLayout(this);sl.setOrientation(1);sl.setPadding(32,0,0,0);
        tv(sl,"1 saved profile",20,Color.WHITE,true);
        tv(sl,"Connection secrets are stored only on this device.",15,GREY,false);
        sr.addView(sl);
        space(l,30);
        LinearLayout profile=card(l);
        LinearLayout pr=row(profile);
        icon(pr,"▦",GREEN);
        LinearLayout pl=new LinearLayout(this);pl.setOrientation(1);pl.setPadding(32,0,0,0);
        LinearLayout titleRow=row(pl);
        tv(titleRow,"BLUE BOY ",20,Color.WHITE,true);
        tv(titleRow,"ACTIVE",13,GREEN,true);
        String proto=s.getString("protocol","SSH");
        tv(pl,"Cameroon 🇨🇲 750 mo · "+proto+" · TLS",15,GREY,false);
        tv(pl,s.getString("host","57.129.41.216")+":"+s.getString("port","8181"),15,GREY,false);
        pr.addView(pl,new LinearLayout.LayoutParams(0,-2,1));
        TextView check=new TextView(this);check.setText("✓");
        check.setTextColor(GREY);check.setTextSize(26);check.setGravity(Gravity.CENTER);
        check.setBackground(bg(Color.rgb(20,45,80),60));
        pr.addView(check,new LinearLayout.LayoutParams(110,110));
        space(profile,30);
        TextView remove=tv(profile,"🗑  Remove profile",16,GREY,false);
        remove.setOnClickListener(v->{
            s.edit().clear().apply();
            Toast.makeText(this,"Profile removed",Toast.LENGTH_SHORT).show();re
