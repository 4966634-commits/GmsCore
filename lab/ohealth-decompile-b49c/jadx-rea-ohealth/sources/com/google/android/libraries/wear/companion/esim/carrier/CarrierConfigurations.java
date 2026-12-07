package com.google.android.libraries.wear.companion.esim.carrier;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.common.collect.ImmutableList;

@PublicApi
/* loaded from: classes4.dex */
public abstract class CarrierConfigurations {

    @PublicApi
    public static abstract class Builder {
        public abstract CarrierConfigurations build();

        public Builder setConfigs(Iterable<Configuration> iterable) {
            zza(ImmutableList.copyOf(iterable));
            return this;
        }

        public abstract Builder zza(ImmutableList immutableList);
    }

    public static Builder builder() {
        zza zzaVar = new zza();
        zzaVar.zza(ImmutableList.of());
        return zzaVar;
    }

    public static CarrierConfigurations getDefaultInstance() {
        return builder().build();
    }

    public abstract ImmutableList<Configuration> getConfigs();

    public abstract Builder toBuilder();
}
