package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class sss implements mss {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        a = dtrVarE.d("measurement.sgtm.preview_mode_enabled", false);
        b = dtrVarE.d("measurement.sgtm.service", false);
        dtrVarE.b("measurement.id.sgtm", 0L);
    }

    @Override // com.oplus.aiunit.vision.mss
    public final boolean zza() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.mss
    public final boolean zzb() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.mss
    public final boolean zzc() {
        return b.f().booleanValue();
    }
}
