package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import s_a.s_a.s_a.s_a;

/* loaded from: classes6.dex */
public class ebq {
    public volatile s_a a = null;
    public String b = null;
    public String c = null;
    public final Object d = new Object();
    public ServiceConnection e = new a();

    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            hbq.a("2014");
            ebq.this.a = s_a.AbstractBinderC0651s_a.s_a(iBinder);
            synchronized (ebq.this.d) {
                hbq.a("2015");
                ebq.this.d.notify();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            hbq.a("2016");
            ebq.this.a = null;
        }
    }

    public static class b {
        public static final ebq a = new ebq();
    }

    public String a(Context context, String str) {
        if (this.a != null) {
            try {
                hbq.a("2011");
                return c(context, str);
            } catch (RemoteException unused) {
                Log.e("IDHelper", "1005");
                return "";
            }
        }
        hbq.a("2009");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(abq.d("Y29tLmhleXRhcC5vcGVuaWQ="), abq.d("Y29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl")));
        intent.setAction(abq.d("YWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ=="));
        hbq.a("2012");
        try {
            if (context.bindService(intent, this.e, 1)) {
                hbq.a("2013");
                if (this.a == null) {
                    synchronized (this.d) {
                        try {
                            if (this.a == null) {
                                this.d.wait(10000L);
                            }
                        } catch (InterruptedException unused2) {
                            Log.e("IDHelper", "1006");
                        }
                    }
                }
            } else {
                Log.e("IDHelper", "1007");
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("1008 ");
            sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
            Log.e("IDHelper", sb.toString());
        }
        if (this.a == null) {
            Log.e("IDHelper", "1004");
            return "";
        }
        try {
            hbq.a("2010");
            return c(context, str);
        } catch (RemoteException unused3) {
            Log.e("IDHelper", "1005");
            return "";
        }
    }

    public synchronized void b(Context context) {
        try {
        } catch (Exception unused) {
            Log.e("IDHelper", "1010");
        }
        if (this.a != null) {
            hbq.a("2019");
            context.unbindService(this.e);
            this.a = null;
        }
    }

    public final String c(Context context, String str) {
        if (TextUtils.isEmpty(this.b)) {
            this.b = context.getPackageName();
        }
        if (TextUtils.isEmpty(this.c)) {
            this.c = abq.b(context, this.b, "SHA1");
        }
        hbq.a("2017");
        if (this.a != null) {
            String strS_a = this.a.s_a(this.b, this.c, str);
            hbq.a("2018");
            return TextUtils.isEmpty(strS_a) ? "" : strS_a;
        }
        Log.e("IDHelper", context.getPackageName() + " 1009");
        return "";
    }
}
