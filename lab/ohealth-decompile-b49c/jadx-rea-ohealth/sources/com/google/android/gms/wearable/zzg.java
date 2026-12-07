package com.google.android.gms.wearable;

import androidx.annotation.Nullable;
import com.google.android.gms.wearable.ConnectionRestrictions;
import java.util.List;

/* loaded from: classes3.dex */
final class zzg extends ConnectionRestrictions.Builder {
    private List zza;
    private List zzb;
    private List zzc;

    public zzg() {
    }

    @Override // com.google.android.gms.wearable.ConnectionRestrictions.Builder
    public final ConnectionRestrictions build() {
        return new ConnectionRestrictions(this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.wearable.ConnectionRestrictions.Builder
    public final ConnectionRestrictions.Builder setAllowedCapabilities(@Nullable List<String> list) {
        this.zzb = list;
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionRestrictions.Builder
    public final ConnectionRestrictions.Builder setAllowedDataItemFilters(@Nullable List<DataItemFilter> list) {
        this.zza = list;
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionRestrictions.Builder
    public final ConnectionRestrictions.Builder setAllowedPackages(@Nullable List<String> list) {
        this.zzc = list;
        return this;
    }

    public zzg(ConnectionRestrictions connectionRestrictions) {
        this.zza = connectionRestrictions.getAllowedDataItemFilters();
        this.zzb = connectionRestrictions.getAllowedCapabilities();
        this.zzc = connectionRestrictions.getAllowedPackages();
    }
}
