package com.google.android.gms.smartdevice.postsetup;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.smartdevice.zzav;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zzap extends zzav {
    final /* synthetic */ nlm zza;

    public zzap(TargetPostSetupClient targetPostSetupClient, nlm nlmVar) {
        this.zza = nlmVar;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzav, com.google.android.gms.internal.smartdevice.zzax
    public final void zzd(Status status, PostSetupAuthData postSetupAuthData) {
        kmm.b(status, postSetupAuthData, this.zza);
    }
}
