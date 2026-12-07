package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class yms implements qms {
    public static final tqr<Boolean> a = new dtr(yqr.a("com.google.android.gms.measurement")).f().e().d("measurement.service.deferred_first_open", true);

    @Override // com.oplus.aiunit.vision.qms
    public final boolean zza() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.qms
    public final boolean zzb() {
        return a.f().booleanValue();
    }
}
