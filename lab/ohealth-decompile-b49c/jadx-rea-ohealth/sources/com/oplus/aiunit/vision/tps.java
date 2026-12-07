package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class tps implements nps {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;
    public static final tqr<Boolean> c;
    public static final tqr<Boolean> d;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        a = dtrVarE.d("measurement.gbraid_campaign.deep_link_gbraid.client.dev", true);
        b = dtrVarE.d("measurement.gbraid_campaign.gbraid.client.dev", false);
        c = dtrVarE.d("measurement.gbraid_campaign.gbraid.service", false);
        d = dtrVarE.d("measurement.gbraid_campaign.market_referrer_gbraid.service", true);
        dtrVarE.b("measurement.id.gbraid_campaign.service", 0L);
    }

    @Override // com.oplus.aiunit.vision.nps
    public final boolean zza() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.nps
    public final boolean zzb() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.nps
    public final boolean zzc() {
        return b.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.nps
    public final boolean zzd() {
        return c.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.nps
    public final boolean zze() {
        return d.f().booleanValue();
    }
}
