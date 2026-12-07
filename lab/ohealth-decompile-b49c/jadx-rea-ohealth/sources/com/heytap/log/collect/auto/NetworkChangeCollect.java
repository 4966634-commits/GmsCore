package com.heytap.log.collect.auto;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.oplus.aiunit.vision.aq9;
import com.oplus.aiunit.vision.fa1;
import com.oplus.aiunit.vision.kji;
import com.oplus.aiunit.vision.qm6;
import com.oplus.aiunit.vision.y2b;

/* loaded from: classes2.dex */
public class NetworkChangeCollect extends BroadcastReceiver {
    public aq9 a;
    public qm6 b;
    public kji c;
    public boolean d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NetworkChangeCollect.this.a != null) {
                NetworkChangeCollect.this.a.a(new y2b("Network_Info", fa1.c(), (byte) 4, null, null, null), NetworkChangeCollect.this.b());
            }
        }
    }

    public static boolean c(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    public int b() {
        return 103;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        qm6 qm6Var;
        if (this.c != null) {
            this.c.t(new y2b("Network_Info", fa1.c(), (byte) 4, null, null, null), b());
        } else {
            new Thread(new a()).start();
        }
        if (c(context) && (qm6Var = this.b) != null && this.d) {
            qm6Var.m();
        }
        this.d = true;
    }
}
