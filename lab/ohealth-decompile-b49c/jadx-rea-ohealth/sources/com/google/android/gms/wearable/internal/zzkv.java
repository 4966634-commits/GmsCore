package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.MessageApi;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzkv extends zzag {
    private MessageApi.MessageListener zza;
    private twa zzb;
    private IntentFilter[] zzc;

    public /* synthetic */ zzkv(c cVar, MessageApi.MessageListener messageListener, twa twaVar, IntentFilter[] intentFilterArr, byte[] bArr) {
        super(cVar);
        this.zza = (MessageApi.MessageListener) ise.l(messageListener);
        this.zzb = (twa) ise.l(twaVar);
        this.zzc = (IntentFilter[]) ise.l(intentFilterArr);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ p2h createFailedResult(Status status) {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* bridge */ /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ((zzpx) bVar).zzv(this, (MessageApi.MessageListener) ise.l(this.zza), (twa) ise.l(this.zzb), (IntentFilter[]) ise.l(this.zzc));
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }
}
