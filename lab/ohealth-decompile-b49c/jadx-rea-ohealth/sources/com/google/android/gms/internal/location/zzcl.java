package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zzcl extends IStatusCallback.Stub {
    final /* synthetic */ Object zza;
    final /* synthetic */ nlm zzb;

    public zzcl(f fVar, Object obj, nlm nlmVar) {
        this.zza = obj;
        this.zzb = nlmVar;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status status) {
        kmm.b(status, this.zza, this.zzb);
    }
}
