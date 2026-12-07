package com.google.android.gms.internal.fitness;

import com.google.android.gms.fitness.result.DataSourcesResult;
import com.oplus.aiunit.vision.ea1;

/* loaded from: classes3.dex */
public final class zzl extends zzbg {
    private final ea1<DataSourcesResult> zzpa;

    public zzl(ea1<DataSourcesResult> ea1Var) {
        this.zzpa = ea1Var;
    }

    @Override // com.google.android.gms.internal.fitness.zzbh
    public final void zza(DataSourcesResult dataSourcesResult) {
        this.zzpa.setResult(dataSourcesResult);
    }
}
