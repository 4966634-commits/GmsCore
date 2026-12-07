package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class iss implements kss {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        dtrVarE.d("measurement.client.sessions.background_sessions_enabled", true);
        a = dtrVarE.d("measurement.client.sessions.enable_fix_background_engagement", false);
        dtrVarE.d("measurement.client.sessions.immediate_start_enabled_foreground", true);
        b = dtrVarE.d("measurement.client.sessions.enable_pause_engagement_in_background", true);
        dtrVarE.d("measurement.client.sessions.remove_expired_session_properties_enabled", true);
        dtrVarE.d("measurement.client.sessions.session_id_enabled", true);
        dtrVarE.b("measurement.id.client.sessions.enable_fix_background_engagement", 0L);
    }

    @Override // com.oplus.aiunit.vision.kss
    public final boolean zza() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.kss
    public final boolean zzb() {
        return b.f().booleanValue();
    }
}
