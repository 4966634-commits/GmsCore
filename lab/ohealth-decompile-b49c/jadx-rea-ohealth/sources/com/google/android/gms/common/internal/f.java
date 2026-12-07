package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.VisibleForTesting;
import java.util.Objects;

@VisibleForTesting
/* loaded from: classes3.dex */
public final class f implements ServiceConnection {
    public final int i;
    public final /* synthetic */ a j;

    public f(a aVar, int i) {
        Objects.requireNonNull(aVar);
        this.j = aVar;
        this.i = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.j.zzf(16);
            return;
        }
        a aVar = this.j;
        synchronized (aVar.zzh()) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                aVar.zzi((iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGmsServiceBroker)) ? new zzaa(iBinder) : (IGmsServiceBroker) iInterfaceQueryLocalInterface);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.j.zzb(0, null, this.i);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        a aVar = this.j;
        synchronized (aVar.zzh()) {
            aVar.zzi(null);
        }
        a aVar2 = this.j;
        int i = this.i;
        Handler handler = aVar2.zzb;
        handler.sendMessage(handler.obtainMessage(6, i, 1));
    }
}
