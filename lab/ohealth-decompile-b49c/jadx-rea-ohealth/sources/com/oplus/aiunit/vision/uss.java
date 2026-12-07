package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class uss implements wss {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        a = dtrVarE.d("measurement.tcf.client", true);
        b = dtrVarE.d("measurement.tcf.service", true);
        dtrVarE.b("measurement.id.tcf.service", 0L);
    }

    @Override // com.oplus.aiunit.vision.wss
    public final boolean zza() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.wss
    public final boolean zzb() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.wss
    public final boolean zzc() {
        return b.f().booleanValue();
    }
}
