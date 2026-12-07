package com.google.android.gms.smartdevice.postsetup;

import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.smartdevice.zzav;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zzaq extends zzav {
    final /* synthetic */ nlm zza;

    public zzaq(TargetPostSetupClient targetPostSetupClient, nlm nlmVar) {
        this.zza = nlmVar;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzav, com.google.android.gms.internal.smartdevice.zzax
    public final void zzg(Status status, Bundle bundle) {
        kmm.b(status, bundle, this.zza);
    }
}
