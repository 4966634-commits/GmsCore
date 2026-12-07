package com.google.android.gms.internal.smartdevice;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import java.util.List;

/* loaded from: classes3.dex */
final class zze extends zzd {
    final /* synthetic */ zzf zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zze(zzf zzfVar, Looper looper) {
        super(looper);
        this.zza = zzfVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            int i = message.what;
            if (i == 0) {
                this.zza.zzb.onCompleted((List) message.obj);
                return;
            }
            if (i == 1) {
                this.zza.zzb.onShowUi((PendingIntent) message.obj);
                return;
            }
            if (i == 2) {
                this.zza.zzb.onError(message.arg1, (String) message.obj);
                return;
            }
            throw new IllegalArgumentException("Unrecognized message: " + message.what);
        } catch (RemoteException e) {
            Log.e("DirectTransferLisHand", "Error invoking ISourceBootstrapListener.", e);
        }
    }
}
