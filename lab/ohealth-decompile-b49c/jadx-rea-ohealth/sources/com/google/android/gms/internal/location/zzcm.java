package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zzcm extends zzp {
    final /* synthetic */ nlm zza;

    public zzcm(f fVar, nlm nlmVar) {
        this.zza = nlmVar;
    }

    @Override // com.google.android.gms.internal.location.zzq
    public final void zzb(Status status, Location location) {
        kmm.b(status, location, this.zza);
    }
}
