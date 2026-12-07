package com.google.android.libraries.wear.companion.esim.carrier;

import com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigurations;
import com.google.common.collect.ImmutableList;

/* loaded from: classes4.dex */
final class zza extends CarrierConfigurations.Builder {
    private ImmutableList zza;

    public zza() {
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigurations.Builder
    public final CarrierConfigurations build() {
        ImmutableList immutableList = this.zza;
        if (immutableList != null) {
            return new zzb(immutableList, null);
        }
        throw new IllegalStateException("Missing required properties: configs");
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigurations.Builder
    public final CarrierConfigurations.Builder zza(ImmutableList immutableList) {
        if (immutableList == null) {
            throw new NullPointerException("Null configs");
        }
        this.zza = immutableList;
        return this;
    }

    public zza(CarrierConfigurations carrierConfigurations) {
        this.zza = carrierConfigurations.getConfigs();
    }
}
