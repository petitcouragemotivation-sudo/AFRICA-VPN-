package com.mrramsen.africavpn;
import android.content.*;
import android.net.VpnService;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.jcraft.jsch.*;
import java.io.*;
import java.net.*;
import java.security.cert.X509Certificate;
import java.util.*;
import javax.net.ssl.*;
public class AfricaVpnService extends VpnService {
    ParcelFileDescriptor tun;
    Session session;
    Thread thread;
    public int onStartCommand(Intent i,int f,int id){
        thread=new Thread(this::runVpn);thread.start();
        return START_STICKY;
    }
    void runVpn(){
        try{
            SharedPreferences s=getSharedPreferences("cfg",0);
            String host=s.getString("host","").trim();
            int port=Integer.parseInt(s.getString("port","443").trim());
            String user=s.getString("user","").trim();
            String pass=s.getString("pass","").trim();
            String sni=s.getString("sni","").trim();
            JSch jsch=new JSch();
            session=jsch.getSession(user,host,port);
            session.setPassword(pass);
            Properties p=new Properties();
            p.put("StrictHostKeyChecking","no");
            session.setConfig(p);
            session.setSocketFactory(new SocketFactory(){
                public Socket createSocket(String h,int po)throws IOException{
                    return tlsSocket(host,port,sni);
                }
                public InputStream getInputStream(Socket so)throws IOException{return so.getInputStream();}
                public OutputStream getOutputStream(Socket so)throws IOException{return so.getOutputStream();}
            });
            session.connect(20000);
            session.setPortForwardingL(1080,"127.0.0.1",1080);
            tun=new Builder().setSession("Africa VPN")
                .addAddress("10.0.0.2",24)
                .addDnsServer("8.8.8.8")
                .addRoute("0.0.0.0",0)
                .setMtu(1500).establish();
            Log.i("AfricaVPN","SSH-TLS connected");
            byte[] buf=new byte[32767];
            InputStream in=new FileInputStream(tun.getFileDescriptor());
            while(tun!=null && in.read(buf)>0){}
        }catch(Exception e){
            Log.e("AfricaVPN","Error",e);stopSelf();
        }
    }
    Socket tlsSocket(String host,int port,String sni)throws IOException{
        try{
            TrustManager[] tm={new X509TrustManager(){
                public void checkClientTrusted(X509Certificate[] c,String a){}
                public void checkServerTrusted(X509Certificate[] c,String a){}
                public X509Certificate[] getAcceptedIssuers(){return new X509Certificate[0];}
            }};
            SSLContext ctx=SSLContext.getInstance("TLS");
            ctx.init(null,tm,null);
            SSLSocket so=(SSLSocket)ctx.getSocketFactory().createSocket();
            protect(so);
            so.connect(new InetSocketAddress(host,port),20000);
            if(!sni.isEmpty()){
                SSLParameters par=so.getSSLParameters();
                par.setServerNames(Collections.singletonList(new SNIHostName(sni)));
                so.setSSLParameters(par);
            }
            so.startHandshake();
            return so;
        }catch(Exception e){throw new IOException(e);}
    }
    public void onDestroy(){
        try{if(tun!=null)tun.close();}catch(Exception e){}
        if(session!=null)session.disconnect();
        tun=null;super.onDestroy();
    }
}
