package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class vps implements xps {
    public static final tqr<Boolean> a = new dtr(yqr.a("com.google.android.gms.measurement")).f().e().d("measurement.gmscore_feature_tracking", true);

    @Override // com.oplus.aiunit.vision.xps
    public final boolean zza() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.xps
    public final boolean zzb() {
        return a.f().booleanValue();
    }
}
