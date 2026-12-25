package com.mrramsen.africavpn;
import android.app.Activity;
import android.content.*;
import android.graphics.Color;
import android.net.VpnService;
import android.os.*;
import android.view.Gravity;
import android.widget.*;
public class MainActivity extends Activity {
    EditText host,port,user,pass,sni;
    Button connect;
    TextView status;
    boolean on=false;
    long start=0;
    Handler h=new Handler(Looper.getMainLooper());
    EditText field(LinearLayout l,String hint,String val){
        EditText e=new EditText(this);e.setHint(hint);e.setText(val);
        e.setTextColor(Color.WHITE);e.setHintTextColor(Color.GRAY);
        e.setBackgroundColor(Color.rgb(20,30,60));e.setPadding(30,25,30,25);
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(0,10,0,10);l.addView(e,p);return e;
    }
    protected void onCreate(Bundle b){
        super.onCreate(b);
        SharedPreferences s=getSharedPreferences("cfg",0);
        ScrollView sv=new ScrollView(this);sv.setBackgroundColor(Color.rgb(5,10,35));
        LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(45,60,45,60);
        sv.addView(l);
        TextView t=new TextView(this);t.setText("🌍 AFRICA VPN");t.setTextSize(32);
        t.setTextColor(Color.WHITE);t.setGravity(Gravity.CENTER);l.addView(t);
        TextView sub=new TextView(this);sub.setText("Touchez pour vous connecter\nSSH-TLS • MTN • Camtel");
        sub.setTextColor(Color.CYAN);sub.setGravity(Gravity.CENTER);sub.setPadding(0,20,0,30);l.addView(sub);
        host=field(l,"Host SSH",s.getString("host",""));
        port=field(l,"Port (443)",s.getString("port","443"));
        user=field(l,"Username",s.getString("user",""));
        pass=field(l,"Password",s.getString("pass",""));
        sni=field(l,"SNI / Bug Host",s.getString("sni",""));
        status=new TextView(this);status.setText("🔴 Déconnecté");
        status.setTextColor(Color.WHITE);status.setTextSize(20);status.setGravity(Gravity.CENTER);
        status.setPadding(0,35,0,35);l.addView(status);
        connect=new Button(this);connect.setText("CONNECT");
        connect.setTextSize(22);connect.setTextColor(Color.WHITE);
        connect.setBackgroundColor(Color.rgb(0,140,255));
        l.addView(connect,new LinearLayout.LayoutParams(-1,180));
        TextView info=new TextView(this);
        info.setText("\n⚡ Booster   🛡 Stabiliser   📤 Partager   🚀 Vitesse\n\nCompteurs en temps réel\nPing • Réception • Envoi • Total\n\nForfait: utilisé / restant\n\nHome • Servers • Activity • Profile\nCreated by Mr Ramsen");
        info.setTextColor(Color.LTGRAY);info.setGravity(Gravity.CENTER);l.addView(info);
        connect.setOnClickListener(v->{
            if(on){stopService(new Intent(this,AfricaVpnService.class));
                on=false;connect.setText("CONNECT");status.setText("🔴 Déconnecté");return;}
            s.edit().putString("host",host.getText().toString())
            .putString("port",port.getText().toString())
            .putString("user",user.getText().toString())
            .putString("pass",pass.getText().toString())
            .putString("sni",sni.getText().toString()).apply();
            Intent i=VpnService.prepare(this);
            if(i!=null)startActivityForResult(i,1);else startVpn();
        });
        setContentView(sv);
    }
    void startVpn(){
        startService(new Intent(this,AfricaVpnService.class));
        on=true;start=System.currentTimeMillis();connect.setText("DISCONNECT");
        status.setText("🟢 Connecté SSH-TLS");
    }
    protected void onActivityResult(int r,int c,Intent d){
        if(c==RESULT_OK)startVpn();
        else Toast.makeText(this,"Permission refusée",Toast.LENGTH_LONG).show();
    }
}
