package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class gss implements ass {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        dtrVarE.d("measurement.collection.enable_session_stitching_token.client.dev", true);
        a = dtrVarE.d("measurement.collection.enable_session_stitching_token.first_open_fix", true);
        b = dtrVarE.d("measurement.session_stitching_token_enabled", false);
        dtrVarE.d("measurement.link_sst_to_sid", true);
    }

    @Override // com.oplus.aiunit.vision.ass
    public final boolean zza() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ass
    public final boolean zzb() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.ass
    public final boolean zzc() {
        return b.f().booleanValue();
    }
}
