package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes3.dex */
public class zzffh {
    private static final int zza = 1;
    private static final int zzb = 2;
    private Context zzc;
    private ConnectivityManager zzd;
    private ConnectivityManager.NetworkCallback zze;
    private zzfjx zzf;
    private Handler zzg;
    private zzffg zzh;

    public zzffh(Context context, Handler handler, zzfjx zzfjxVar) {
        this.zzc = context;
        this.zzg = handler;
        this.zzf = zzfjxVar;
        this.zzd = (ConnectivityManager) context.getSystemService("connectivity");
        this.zzh = new zzffg(this, handler.getLooper());
    }

    private boolean zzg() {
        NetworkInfo activeNetworkInfo = this.zzd.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.getType() == 1;
    }

    private boolean zzh() {
        boolean zZzk = this.zzf.zze() == 5 ? this.zzf.zzk() : false;
        OdsaLog.d("mobileDataOn : " + zZzk);
        return zZzk;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzi(Network network) {
        this.zzd.bindProcessToNetwork(network);
    }

    public void zza(int i, int i2, int i3) {
        if (!zzh()) {
            this.zzg.sendEmptyMessage(i3);
            return;
        }
        if (!zzg()) {
            this.zzg.sendEmptyMessage(i);
            return;
        }
        OdsaLog.d("Wifi is connected");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addCapability(12);
        builder.addTransportType(0);
        this.zze = new zzfff(this, i);
        this.zzd.requestNetwork(builder.build(), this.zze);
        this.zzh.obtainMessage(1, i2, 0).sendToTarget();
    }

    public void zzb() {
        if (this.zze != null) {
            zzi(null);
            this.zzd.unregisterNetworkCallback(this.zze);
            this.zze = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0040 A[Catch: Exception -> 0x0038, TryCatch #0 {Exception -> 0x0038, blocks: (B:3:0x0006, B:5:0x000a, B:7:0x0013, B:10:0x0025, B:12:0x002b, B:14:0x0031, B:20:0x0040, B:21:0x0049, B:23:0x004f, B:25:0x0057, B:27:0x0085, B:26:0x0064, B:17:0x003a), top: B:33:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String zzc() {
        LinkProperties linkProperties;
        OdsaLog.d("getIpAddressFromLinkProp");
        try {
            ConnectivityManager connectivityManager = this.zzd;
            if (connectivityManager != null) {
                for (Network network : connectivityManager.getAllNetworks()) {
                    NetworkInfo networkInfo = this.zzd.getNetworkInfo(network);
                    NetworkCapabilities networkCapabilities = this.zzd.getNetworkCapabilities(network);
                    if (networkInfo != null && networkCapabilities != null && networkCapabilities.hasTransport(0) && networkInfo.isConnected()) {
                        linkProperties = this.zzd.getLinkProperties(network);
                        break;
                    }
                }
                linkProperties = null;
                if (linkProperties != null) {
                    String string = null;
                    for (LinkAddress linkAddress : linkProperties.getLinkAddresses()) {
                        string = string == null ? linkAddress.getAddress().getHostAddress().toString() : string.concat(Consistents.CONTACT_DOS + linkAddress.getAddress().getHostAddress().toString());
                        OdsaLog.d("ip : " + string);
                    }
                    return string;
                }
            } else {
                linkProperties = null;
                if (linkProperties != null) {
                }
            }
        } catch (Exception e) {
            OdsaLog.d(e.toString());
        }
        OdsaLog.d("ip address is null");
        return null;
    }
}
