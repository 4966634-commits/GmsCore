package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* loaded from: classes12.dex */
public class tqc extends l6a {
    public String a = "";
    public String b = "";
    public boolean c = false;
    public String d = "";

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        r4 = r2.getHostAddress();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        if (r4 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(Context context) throws SocketException {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.checkPermission("android.permission.INTERNET", context.getPackageName()) != 0 || packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
            return "NOP";
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            loop0: while (true) {
                if (!networkInterfaces.hasMoreElements()) {
                    break;
                }
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
                        break loop0;
                    }
                }
            }
            return "";
        } catch (Exception e) {
            x1b.b(e.toString());
            return "ERR";
        }
    }

    @Override // com.oplus.aiunit.vision.l6a
    public boolean b(Context context) {
        f(context);
        g(context);
        e(context);
        return false;
    }

    @Override // com.oplus.aiunit.vision.l6a
    public void c(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("networkType", this.a);
        jsonObject2.addProperty("cellIP", this.b);
        jsonObject2.addProperty("isVpn", Boolean.valueOf(this.c));
        jsonObject2.addProperty("vpnIP", this.d);
        jsonObject.add("NetInfo", jsonObject2);
    }

    public final void e(Context context) {
        if (!TextUtils.isEmpty(this.a)) {
            this.b = d(context);
        } else if (this.c) {
            this.d = d(context);
        }
    }

    public final void f(Context context) {
        if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
            this.a = "NOP";
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        String subtypeName = "";
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                    subtypeName = activeNetworkInfo.getSubtypeName();
                }
            } catch (Exception e) {
                x1b.b(e.toString());
                subtypeName = "ERR";
            }
        }
        this.a = subtypeName;
    }

    public final void g(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null || !networkCapabilities.hasTransport(4)) {
                return;
            }
            this.c = true;
        } catch (Exception e) {
            x1b.b(e.toString());
        }
    }
}
