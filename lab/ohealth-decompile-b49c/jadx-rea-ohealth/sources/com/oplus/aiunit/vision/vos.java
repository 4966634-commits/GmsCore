package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class vos implements uns {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;
    public static final tqr<Boolean> c;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        dtrVarE.d("measurement.client.ad_id_consent_fix", true);
        dtrVarE.d("measurement.service.consent.aiid_reset_fix", false);
        dtrVarE.d("measurement.service.consent.aiid_reset_fix2", true);
        a = dtrVarE.d("measurement.service.consent.app_start_fix", true);
        b = dtrVarE.d("measurement.service.consent.params_on_fx", true);
        c = dtrVarE.d("measurement.service.consent.pfo_on_fx", true);
    }

    @Override // com.oplus.aiunit.vision.uns
    public final boolean zza() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.uns
    public final boolean zzb() {
        return b.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.uns
    public final boolean zzc() {
        return c.f().booleanValue();
    }
}
