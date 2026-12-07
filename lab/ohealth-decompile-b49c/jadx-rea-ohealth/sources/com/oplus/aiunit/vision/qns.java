package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class qns implements sns {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        dtrVarE.d("measurement.collection.event_safelist", true);
        a = dtrVarE.d("measurement.service.store_null_safelist", true);
        b = dtrVarE.d("measurement.service.store_safelist", true);
    }

    @Override // com.oplus.aiunit.vision.sns
    public final boolean zza() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.sns
    public final boolean zzb() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.sns
    public final boolean zzc() {
        return b.f().booleanValue();
    }
}
