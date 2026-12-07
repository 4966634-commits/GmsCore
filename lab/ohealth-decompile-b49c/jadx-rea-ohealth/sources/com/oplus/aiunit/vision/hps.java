package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class hps implements bps {
    public static final tqr<Boolean> a = new dtr(yqr.a("com.google.android.gms.measurement")).f().e().d("measurement.fix_engagement_on_reset_analytics_data", true);

    @Override // com.oplus.aiunit.vision.bps
    public final boolean zza() {
        return a.f().booleanValue();
    }
}
