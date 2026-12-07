package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class ons implements gns {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;
    public static final tqr<Boolean> c;
    public static final tqr<Boolean> d;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        dtrVarE.d("measurement.dma_consent.client", true);
        dtrVarE.d("measurement.dma_consent.client_bow_check2", true);
        a = dtrVarE.d("measurement.dma_consent.separate_service_calls_fix", false);
        dtrVarE.d("measurement.dma_consent.service", true);
        b = dtrVarE.d("measurement.dma_consent.service_database_update_fix", true);
        dtrVarE.d("measurement.dma_consent.service_dcu_event", true);
        c = dtrVarE.d("measurement.dma_consent.service_dcu_event2", true);
        dtrVarE.d("measurement.dma_consent.service_npa_remote_default", true);
        dtrVarE.d("measurement.dma_consent.service_split_batch_on_consent", true);
        d = dtrVarE.d("measurement.dma_consent.set_consent_inline_on_worker", false);
        dtrVarE.b("measurement.id.dma_consent.separate_service_calls_fix", 0L);
    }

    @Override // com.oplus.aiunit.vision.gns
    public final boolean zza() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.gns
    public final boolean zzb() {
        return b.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.gns
    public final boolean zzc() {
        return c.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.gns
    public final boolean zzd() {
        return d.f().booleanValue();
    }
}
