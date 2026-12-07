package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.CapabilityApi;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
final class zzat extends zzag {
    private CapabilityApi.CapabilityListener zza;

    public /* synthetic */ zzat(c cVar, CapabilityApi.CapabilityListener capabilityListener, byte[] bArr) {
        super(cVar);
        this.zza = capabilityListener;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ p2h createFailedResult(Status status) {
        this.zza = null;
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* bridge */ /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ((zzpx) bVar).zzI(this, this.zza);
        this.zza = null;
    }
}
