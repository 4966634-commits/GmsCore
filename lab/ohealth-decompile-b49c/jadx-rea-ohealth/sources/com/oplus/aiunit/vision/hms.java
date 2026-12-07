package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class hms implements yls {
    public static final tqr<Long> a;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        dtrVarE.d("measurement.client.consent_state_v1", true);
        dtrVarE.d("measurement.client.3p_consent_state_v1", true);
        dtrVarE.d("measurement.service.consent_state_v1_W36", true);
        a = dtrVarE.b("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.oplus.aiunit.vision.yls
    public final long zza() {
        return a.f().longValue();
    }
}
