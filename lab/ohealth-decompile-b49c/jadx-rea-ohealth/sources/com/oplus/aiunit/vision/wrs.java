package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class wrs implements yrs {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;
    public static final tqr<Boolean> c;
    public static final tqr<Boolean> d;
    public static final tqr<Boolean> e;
    public static final tqr<Boolean> f;
    public static final tqr<Boolean> g;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        a = dtrVarE.d("measurement.rb.attribution.client2", true);
        dtrVarE.d("measurement.rb.attribution.dma_fix", true);
        b = dtrVarE.d("measurement.rb.attribution.followup1.service", false);
        dtrVarE.d("measurement.rb.attribution.index_out_of_bounds_fix", true);
        c = dtrVarE.d("measurement.rb.attribution.registration_regardless_consent", false);
        d = dtrVarE.d("measurement.rb.attribution.service", true);
        e = dtrVarE.d("measurement.rb.attribution.enable_trigger_redaction", true);
        f = dtrVarE.d("measurement.rb.attribution.uuid_generation", true);
        dtrVarE.b("measurement.id.rb.attribution.improved_retry", 0L);
        g = dtrVarE.d("measurement.rb.attribution.improved_retry", true);
    }

    @Override // com.oplus.aiunit.vision.yrs
    public final boolean zza() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.yrs
    public final boolean zzb() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.yrs
    public final boolean zzc() {
        return b.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.yrs
    public final boolean zzd() {
        return c.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.yrs
    public final boolean zze() {
        return d.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.yrs
    public final boolean zzf() {
        return e.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.yrs
    public final boolean zzg() {
        return f.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.yrs
    public final boolean zzh() {
        return g.f().booleanValue();
    }
}
