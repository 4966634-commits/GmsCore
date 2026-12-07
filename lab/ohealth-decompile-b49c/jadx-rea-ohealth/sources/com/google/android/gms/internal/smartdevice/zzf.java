package com.google.android.gms.internal.smartdevice;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.smartdevice.d2d.AccountTransferResult;
import com.google.android.gms.smartdevice.d2d.DirectTransferListener;
import com.oplus.aiunit.vision.ise;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzf extends zzh {

    @SuppressLint({"HandlerLeak"})
    protected final Handler zza;
    private final DirectTransferListener zzb;

    public zzf(Looper looper, DirectTransferListener directTransferListener) {
        this.zzb = (DirectTransferListener) ise.l(directTransferListener);
        this.zza = new zze(this, looper);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzi
    public final void zzb(AccountTransferResult[] accountTransferResultArr) throws RemoteException {
        this.zza.sendMessage(this.zza.obtainMessage(0, Arrays.asList(accountTransferResultArr)));
    }

    @Override // com.google.android.gms.internal.smartdevice.zzi
    public final void zzc(int i, String str) {
        Handler handler = this.zza;
        handler.sendMessage(handler.obtainMessage(2, i, 0, str));
    }

    @Override // com.google.android.gms.internal.smartdevice.zzi
    public final void zzd(PendingIntent pendingIntent) {
        Handler handler = this.zza;
        handler.sendMessage(handler.obtainMessage(1, pendingIntent));
    }
}
