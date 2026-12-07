package com.google.android.libraries.wear.companion.esim.carrier;

import com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigurations;
import com.google.common.collect.ImmutableList;

/* loaded from: classes4.dex */
final class zzb extends CarrierConfigurations {
    private final ImmutableList zza;

    public /* synthetic */ zzb(ImmutableList immutableList, byte[] bArr) {
        this.zza = immutableList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CarrierConfigurations) {
            return this.zza.equals(((CarrierConfigurations) obj).getConfigs());
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigurations
    public final ImmutableList<Configuration> getConfigs() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    @Override // com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigurations
    public final CarrierConfigurations.Builder toBuilder() {
        return new zza(this);
    }

    public final String toString() {
        String string = this.zza.toString();
        StringBuilder sb = new StringBuilder(string.length() + 31);
        sb.append("CarrierConfigurations{configs=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }
}
