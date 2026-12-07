package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class kms implements nms {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;
    public static final tqr<Boolean> c;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        a = dtrVarE.d("measurement.consent.stop_reset_on_storage_denied.client", true);
        b = dtrVarE.d("measurement.consent.stop_reset_on_storage_denied.service", true);
        dtrVarE.b("measurement.id.consent.stop_reset_on_storage_denied.service", 0L);
        c = dtrVarE.d("measurement.consent.scrub_audience_data_analytics_consent", true);
    }

    @Override // com.oplus.aiunit.vision.nms
    public final boolean zza() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.nms
    public final boolean zzb() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.nms
    public final boolean zzc() {
        return b.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.nms
    public final boolean zzd() {
        return c.f().booleanValue();
    }
}
