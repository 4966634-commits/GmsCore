package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class yts extends sg8 {
    public final HashMap g = new HashMap();
    public final Context h;
    public volatile Handler i;
    public final crs j;
    public final vy3 k;
    public final long l;
    public final long m;

    @Nullable
    public volatile Executor n;

    public yts(Context context, Looper looper, @Nullable Executor executor) {
        crs crsVar = new crs(this, null);
        this.j = crsVar;
        this.h = context.getApplicationContext();
        this.i = new flr(looper, crsVar);
        this.k = vy3.b();
        this.l = 5000L;
        this.m = 300000L;
        this.n = executor;
    }

    @Override // com.oplus.aiunit.vision.sg8
    public final ConnectionResult e(zks zksVar, ServiceConnection serviceConnection, String str, @Nullable Executor executor) {
        ConnectionResult connectionResultJ;
        ise.m(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.g;
        synchronized (map) {
            try {
                los losVar = (los) map.get(zksVar);
                if (executor == null) {
                    executor = this.n;
                }
                if (losVar == null) {
                    losVar = new los(this, zksVar);
                    losVar.b(serviceConnection, serviceConnection, str);
                    connectionResultJ = losVar.j(str, executor);
                    map.put(zksVar, losVar);
                } else {
                    this.i.removeMessages(0, zksVar);
                    if (losVar.f(serviceConnection)) {
                        String string = zksVar.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(string);
                        throw new IllegalStateException(sb.toString());
                    }
                    losVar.b(serviceConnection, serviceConnection, str);
                    int iE = losVar.e();
                    if (iE == 1) {
                        serviceConnection.onServiceConnected(losVar.i(), losVar.h());
                    } else if (iE == 2) {
                        connectionResultJ = losVar.j(str, executor);
                    }
                    connectionResultJ = null;
                }
                if (losVar.d()) {
                    return ConnectionResult.RESULT_SUCCESS;
                }
                if (connectionResultJ == null) {
                    connectionResultJ = new ConnectionResult(-1);
                }
                return connectionResultJ;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.sg8
    public final void g(zks zksVar, ServiceConnection serviceConnection, String str) {
        ise.m(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.g;
        synchronized (map) {
            try {
                los losVar = (los) map.get(zksVar);
                if (losVar == null) {
                    String string = zksVar.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                if (!losVar.f(serviceConnection)) {
                    String string2 = zksVar.toString();
                    StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(string2);
                    throw new IllegalStateException(sb2.toString());
                }
                losVar.c(serviceConnection, str);
                if (losVar.g()) {
                    this.i.sendMessageDelayed(this.i.obtainMessage(0, zksVar), this.l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(Looper looper) {
        synchronized (this.g) {
            this.i = new flr(looper, this.j);
        }
    }

    public final /* synthetic */ HashMap i() {
        return this.g;
    }

    public final /* synthetic */ Context j() {
        return this.h;
    }

    public final /* synthetic */ Handler k() {
        return this.i;
    }

    public final /* synthetic */ vy3 l() {
        return this.k;
    }

    public final /* synthetic */ long m() {
        return this.m;
    }
}
