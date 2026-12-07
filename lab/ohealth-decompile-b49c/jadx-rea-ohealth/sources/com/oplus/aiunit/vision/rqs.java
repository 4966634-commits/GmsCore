package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class rqs implements lqs {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;
    public static final tqr<Boolean> c;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        a = dtrVarE.d("measurement.sdk.collection.deep_link_gclid.client.dev", false);
        dtrVarE.d("measurement.sdk.collection.enable_extend_user_property_size", true);
        dtrVarE.d("measurement.sdk.collection.last_deep_link_referrer2", true);
        b = dtrVarE.d("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        c = dtrVarE.d("measurement.sdk.collection.market_referrer_gclid.service", false);
        dtrVarE.b("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.oplus.aiunit.vision.lqs
    public final boolean zza() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.lqs
    public final boolean zzb() {
        return b.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.lqs
    public final boolean zzc() {
        return c.f().booleanValue();
    }
}
