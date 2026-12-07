package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlayer;
import com.heytap.health.annotation.ProcessName;
import com.oplus.aiunit.vision.zf0;
import com.oplus.health.apiprovider.IServiceManager;
import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public class ew9 {
    public final Context a;
    public final String b;
    public final ProcessName c;
    public zf0<IServiceManager> d;

    public ew9(Context context, String str, ProcessName processName) {
        this.a = context;
        this.b = str;
        this.c = processName;
        Intent intent = new Intent();
        intent.setPackage(str);
        intent.setAction(str + ".apiprovider.SERVICE_ACTION" + processName.mPName);
        StringBuilder sb = new StringBuilder();
        sb.append("ISM");
        sb.append(processName.mTag);
        zf0<IServiceManager> zf0Var = new zf0<>(sb.toString(), context, intent, new zf0.e() { // from class: com.oplus.aiunit.vision.bw9
            @Override // com.oplus.aiunit.vision.zf0.e
            public final Object a(IBinder iBinder) {
                return IServiceManager.Stub.asInterface(iBinder);
            }
        });
        this.d = zf0Var;
        zf0Var.v(30000);
    }

    public final IServiceManager c() {
        if (this.a == null) {
            throw new NullPointerException("ClientManager context cannot be null");
        }
        Uri uri = Uri.parse("content://" + this.b + ".apiprovider.authorities" + this.c.mPName);
        long jUptimeMillis = SystemClock.uptimeMillis();
        String str = "query: provider proc=" + this.c.mPName + " myPid=" + Process.myPid();
        nbn.b(4000L, str);
        try {
            Cursor cursorQuery = this.a.getContentResolver().query(uri, null, "ISM", null, null);
            try {
                nbn.d();
                f2b.o("ISMRequester", str + " delay=" + (SystemClock.uptimeMillis() - jUptimeMillis));
                if (cursorQuery == null) {
                    f2b.o("ISMRequester", str + " query=null");
                    if (cursorQuery == null) {
                        return null;
                    }
                    cursorQuery.close();
                    return null;
                }
                try {
                    IServiceManager iServiceManagerAsInterface = IServiceManager.Stub.asInterface(cursorQuery.getExtras().getBinder("ISM"));
                    cursorQuery.close();
                    return iServiceManagerAsInterface;
                } catch (Exception e) {
                    f2b.v("ISMRequester", str + " getExtras exception " + e);
                    cursorQuery.close();
                    return null;
                }
            } finally {
            }
        } catch (Throwable th) {
            f2b.v("ISMRequester", str + " exception=" + th);
            return null;
        }
    }

    public final IServiceManager d() {
        String str = "query: service proc=" + this.c.mPName + " myPid=" + Process.myPid();
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            return (IServiceManager) this.d.s();
        } finally {
            f2b.o("ISMRequester", str + " delay=" + (SystemClock.uptimeMillis() - jUptimeMillis));
        }
    }

    public synchronized IServiceManager e() {
        IServiceManager iServiceManager;
        m7e m7eVar = new m7e(new Callable() { // from class: com.oplus.aiunit.vision.cw9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.i.c();
            }
        }, new Callable() { // from class: com.oplus.aiunit.vision.dw9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.i.d();
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        iServiceManager = (IServiceManager) m7eVar.c(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, 5000L);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = new StringBuilder();
        sb.append("getISM: cost ");
        sb.append(jCurrentTimeMillis2);
        sb.append(" success=");
        sb.append(iServiceManager != null);
        f2b.o("ISMRequester", sb.toString());
        return iServiceManager;
    }
}
