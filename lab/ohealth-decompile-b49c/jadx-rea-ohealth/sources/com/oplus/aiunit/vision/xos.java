package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class xos implements zos {
    public static final tqr<Boolean> a;
    public static final tqr<Boolean> b;
    public static final tqr<Boolean> c;

    static {
        dtr dtrVarE = new dtr(yqr.a("com.google.android.gms.measurement")).f().e();
        dtrVarE.d("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        a = dtrVarE.d("measurement.audience.refresh_event_count_filters_timestamp", false);
        b = dtrVarE.d("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        c = dtrVarE.d("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.oplus.aiunit.vision.zos
    public final boolean zza() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zos
    public final boolean zzb() {
        return a.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.zos
    public final boolean zzc() {
        return b.f().booleanValue();
    }

    @Override // com.oplus.aiunit.vision.zos
    public final boolean zzd() {
        return c.f().booleanValue();
    }
}
