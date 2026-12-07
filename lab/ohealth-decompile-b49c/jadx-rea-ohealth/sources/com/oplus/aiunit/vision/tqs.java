package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class tqs implements mrs {
    public static final tqr<Boolean> a;
    public static final tqr<Double> b;
    public static final tqr<Long> c;
    public static final tqr<Long> d;
    public static final tqr<String> e;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        a = dtrVarE.d("measurement.test.boolean_flag", false);
        b = dtrVarE.a("measurement.test.double_flag", -3.0d);
        c = dtrVarE.b("measurement.test.int_flag", -2L);
        d = dtrVarE.b("measurement.test.long_flag", -1L);
        e = dtrVarE.c("measurement.test.string_flag", "---");
    }

    @Override // com.oplus.aiunit.vision.mrs
    public final double zza() {
        return b.f().doubleValue();
    }

    @Override // com.oplus.aiunit.vision.mrs
    public final long zzb() {
        return c.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.mrs
    public final long zzc() {
        return d.f().longValue();
    }

    @Override // com.oplus.aiunit.vision.mrs
    public final String zzd() {
        return e.f();
    }

    @Override // com.oplus.aiunit.vision.mrs
    public final boolean zze() {
        return a.f().booleanValue();
    }
}
