package com.google.android.gms.internal.smartdevice;

import android.app.PendingIntent;
import com.google.android.gms.common.api.b;
import com.google.android.gms.smartdevice.d2d.AccountTransferResult;
import com.google.android.gms.smartdevice.d2d.DirectTransferListener;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzg implements DirectTransferListener {
    private final DirectTransferListener zza;
    private final b zzb;
    private final zzm zzc;
    private final String zzd;

    public zzg(DirectTransferListener directTransferListener, b bVar, zzm zzmVar, String str) {
        this.zza = directTransferListener;
        this.zzb = bVar;
        this.zzc = zzmVar;
        this.zzd = str;
    }

    @Override // com.google.android.gms.smartdevice.d2d.DirectTransferListener
    public final void onCompleted(List<AccountTransferResult> list) {
        this.zzc.zze(this.zzb, this.zzd);
        this.zza.onCompleted(list);
    }

    @Override // com.google.android.gms.smartdevice.d2d.DirectTransferListener
    public final void onError(int i, String str) {
        this.zzc.zze(this.zzb, this.zzd);
        this.zza.onError(i, str);
    }

    @Override // com.google.android.gms.smartdevice.d2d.DirectTransferListener
    public final void onShowUi(PendingIntent pendingIntent) {
        this.zza.onShowUi(pendingIntent);
    }
}
