package com.mrramsen.africavpn;
import android.content.Intent;
import android.net.VpnService;
import android.os.ParcelFileDescriptor;
public class AfricaVpnService extends VpnService {
    ParcelFileDescriptor tun;
    public int onStartCommand(Intent intent,int flags,int startId){
        if(intent!=null && "STOP".equals(intent.getAction())){
            stopVpn();stopSelf();return START_NOT_STICKY;
        }
        try{
            if(tun==null){
                tun=new Builder()
                    .setSession("BLUE VPN")
                    .addAddress("10.0.0.2",32)
                    .addRoute("0.0.0.0",0)
                    .addDnsServer("8.8.8.8")
                    .setMtu(1500)
                    .establish();
            }
        }catch(Exception e){}
        return START_STICKY;
    }
    void stopVpn(){
        try{if(tun!=null)tun.close();}catch(Exception e){}
        tun=null;
    }
    public void onRevoke(){stopVpn();super.onRevoke();}
    public void onDestroy(){stopVpn();super.onDestroy();}
}
