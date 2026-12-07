package com.google.android.gms.smartdevice.postsetup;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.smartdevice.zzav;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zzm extends zzav {
    final /* synthetic */ nlm zza;

    public zzm(PostSetupClient postSetupClient, nlm nlmVar) {
        this.zza = nlmVar;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzav, com.google.android.gms.internal.smartdevice.zzax
    public final void zza(Status status, StartServiceResponse startServiceResponse) {
        kmm.b(status, startServiceResponse, this.zza);
    }
}
