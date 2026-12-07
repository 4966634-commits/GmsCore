package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.bus;
import com.oplus.aiunit.vision.esr;
import com.oplus.aiunit.vision.ics;

/* loaded from: classes3.dex */
final class zzm extends zzn {
    private final /* synthetic */ ics zzag;

    public zzm(ics icsVar) {
    }

    @Override // com.google.android.gms.internal.auth.zzn, com.google.android.gms.auth.account.zza
    public final void zza(boolean z) {
        new bus(z ? Status.RESULT_SUCCESS : esr.a);
        throw null;
    }
}
