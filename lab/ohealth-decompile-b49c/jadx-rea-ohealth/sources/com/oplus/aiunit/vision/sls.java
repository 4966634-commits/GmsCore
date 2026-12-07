package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class sls implements vls {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        a = dtrVarE.d("measurement.consent_regional_defaults.client", false);
        b = dtrVarE.d("measurement.consent_regional_defaults.service", false);
    }

    @Override // com.oplus.aiunit.vision.vls
    public final boolean zza() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.vls
    public final boolean zzb() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.vls
    public final boolean zzc() {
        return b.f().booleanValue();
    }
}
