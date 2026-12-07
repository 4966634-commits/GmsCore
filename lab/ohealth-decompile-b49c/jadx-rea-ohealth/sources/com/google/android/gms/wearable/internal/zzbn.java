package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.ChannelApi;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
final class zzbn extends zzag {
    private final String zza;
    private ChannelApi.ChannelListener zzb;

    public zzbn(c cVar, ChannelApi.ChannelListener channelListener, String str) {
        super(cVar);
        this.zzb = (ChannelApi.ChannelListener) ise.l(channelListener);
        this.zza = str;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ p2h createFailedResult(Status status) {
        this.zzb = null;
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* bridge */ /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ((zzpx) bVar).zzJ(this, this.zzb, this.zza);
        this.zzb = null;
    }
}
