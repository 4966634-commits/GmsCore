package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.common.d;
import com.oplus.aiunit.vision.avh;
import io.grpc.Status;

/* loaded from: classes3.dex */
final class zzizx extends avh {
    final /* synthetic */ d zza;

    public zzizx(d dVar) {
        this.zza = dVar;
    }

    @Override // com.oplus.aiunit.vision.avh
    public final Status checkAuthorization(int i) {
        return this.zza.c(i) ? Status.e : Status.l.r("Rejected by (1st-party only) security policy");
    }
}
