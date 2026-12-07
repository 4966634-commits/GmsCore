package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import s_a.s_a.s_a.s_b;

/* loaded from: classes12.dex */
public class dbq {
    public volatile s_b a = null;
    public String b = null;
    public String c = null;
    public final Object d = new Object();
    public ServiceConnection e = new a();

    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            bbq.a("2014");
            dbq.this.a = s_b.s_a.s_a(iBinder);
            synchronized (dbq.this.d) {
                bbq.a("2015");
                dbq.this.d.notify();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            bbq.a("2016");
            dbq.this.a = null;
        }
    }

    public static class b {
        public static final dbq a = new dbq();
    }

    public final String a(Context context, String str) {
        if (TextUtils.isEmpty(this.b)) {
            this.b = context.getPackageName();
        }
        if (TextUtils.isEmpty(this.c)) {
            this.c = abq.b(context, this.b, "SHA1");
        }
        bbq.a("2017");
        if (this.a != null) {
            String strS_b = this.a.s_b(this.b, this.c, str);
            bbq.a("2018");
            return TextUtils.isEmpty(strS_b) ? "" : strS_b;
        }
        Log.e("StdIDHelper", context.getPackageName() + " 1009");
        return "";
    }

    public synchronized void b(Context context) {
        try {
        } catch (Exception unused) {
            Log.e("StdIDHelper", "1010");
        }
        if (this.a != null) {
            bbq.a("2019");
            context.unbindService(this.e);
            this.a = null;
        }
    }

    public synchronized String c(Context context, String str) {
        if (this.a != null) {
            try {
                bbq.a("2011");
                return a(context, str);
            } catch (RemoteException unused) {
                Log.e("StdIDHelper", "1005");
                return "";
            }
        }
        bbq.a("2009");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.oplus.stdid", "com.oplus.stdid.IdentifyService"));
        intent.setAction("action.com.oplus.stdid.ID_SERVICE");
        bbq.a("2012");
        try {
            if (context.bindService(intent, this.e, 1)) {
                bbq.a("2013");
                if (this.a == null) {
                    synchronized (this.d) {
                        try {
                        } catch (InterruptedException unused2) {
                            Log.e("StdIDHelper", "1006");
                        }
                        if (this.a == null) {
                            this.d.wait(10000L);
                        }
                    }
                }
            } else {
                Log.e("StdIDHelper", "1007");
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("1008 ");
            sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
            Log.e("StdIDHelper", sb.toString());
        }
        if (this.a == null) {
            Log.e("StdIDHelper", "1004");
            return "";
        }
        try {
            bbq.a("2010");
            return a(context, str);
        } catch (RemoteException unused3) {
            Log.e("StdIDHelper", "1005");
            return "";
        }
    }
}
