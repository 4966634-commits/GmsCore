package com.google.android.gms.wearable;

import androidx.annotation.Nullable;
import com.google.android.gms.wearable.ConnectionDelayFilters;
import java.util.List;

/* loaded from: classes3.dex */
final class zzf extends ConnectionDelayFilters.Builder {
    private List zza;

    public zzf() {
    }

    @Override // com.google.android.gms.wearable.ConnectionDelayFilters.Builder
    public final ConnectionDelayFilters build() {
        return new ConnectionDelayFilters(this.zza);
    }

    @Override // com.google.android.gms.wearable.ConnectionDelayFilters.Builder
    public final ConnectionDelayFilters.Builder setDataItemFilters(@Nullable List<DataItemFilter> list) {
        this.zza = list;
        return this;
    }

    public zzf(ConnectionDelayFilters connectionDelayFilters) {
        this.zza = connectionDelayFilters.getDataItemFilters();
    }
}
