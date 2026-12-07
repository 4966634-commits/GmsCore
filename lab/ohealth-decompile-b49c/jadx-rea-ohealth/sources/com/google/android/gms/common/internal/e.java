package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.oplus.aiunit.vision.flr;
import com.oplus.aiunit.vision.oxq;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class e extends flr {
    public final /* synthetic */ a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar, Looper looper) {
        super(looper);
        Objects.requireNonNull(aVar);
        this.b = aVar;
    }

    public static final void a(Message message) {
        oxq oxqVar = (oxq) message.obj;
        if (oxqVar != null) {
            oxqVar.c();
        }
    }

    public static final boolean b(Message message) {
        int i = message.what;
        return i == 2 || i == 1 || i == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        a aVar = this.b;
        if (aVar.zzd.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i = message.what;
        if ((i == 1 || i == 7 || ((i == 4 && !aVar.enableLocalFallback()) || message.what == 5)) && !aVar.isConnecting()) {
            a(message);
            return;
        }
        int i2 = message.what;
        if (i2 == 4) {
            aVar.zzn(new ConnectionResult(message.arg2));
            if (aVar.zzg() && !aVar.zzo()) {
                aVar.zzd(3, null);
                return;
            }
            ConnectionResult connectionResultZzm = aVar.zzm() != null ? aVar.zzm() : new ConnectionResult(8);
            aVar.zzc.a(connectionResultZzm);
            aVar.onConnectionFailed(connectionResultZzm);
            return;
        }
        if (i2 == 5) {
            ConnectionResult connectionResultZzm2 = aVar.zzm() != null ? aVar.zzm() : new ConnectionResult(8);
            aVar.zzc.a(connectionResultZzm2);
            aVar.onConnectionFailed(connectionResultZzm2);
            return;
        }
        if (i2 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            aVar.zzc.a(connectionResult);
            aVar.onConnectionFailed(connectionResult);
            return;
        }
        if (i2 == 6) {
            aVar.zzd(5, null);
            if (aVar.zzk() != null) {
                aVar.zzk().onConnectionSuspended(message.arg2);
            }
            aVar.onConnectionSuspended(message.arg2);
            aVar.zze(5, 1, null);
            return;
        }
        if (i2 == 2 && !aVar.isConnected()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((oxq) message.obj).b();
            return;
        }
        int i3 = message.what;
        StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 34);
        sb.append("Don't know how to handle message: ");
        sb.append(i3);
        Log.wtf("GmsClient", sb.toString(), new Exception());
    }
}
