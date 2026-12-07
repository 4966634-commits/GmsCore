package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class hqs implements jqs {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        a = dtrVarE.d("measurement.item_scoped_custom_parameters.client", true);
        b = dtrVarE.d("measurement.item_scoped_custom_parameters.service", true);
    }

    @Override // com.oplus.aiunit.vision.jqs
    public final boolean zza() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.jqs
    public final boolean zzb() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.jqs
    public final boolean zzc() {
        return b.f().booleanValue();
    }
}
