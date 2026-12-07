package com.google.android.libraries.wear.companion.init.configuration;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigsProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/EsimConfiguration;", "", "carrierConfigsProvider", "Lcom/google/android/libraries/wear/companion/esim/carrier/CarrierConfigsProvider;", "isCarrierConfigsOverrideEnabled", "", "enforceUrlAllowedList", "<init>", "(Lcom/google/android/libraries/wear/companion/esim/carrier/CarrierConfigsProvider;Ljava/lang/Boolean;Z)V", "getCarrierConfigsProvider", "()Lcom/google/android/libraries/wear/companion/esim/carrier/CarrierConfigsProvider;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEnforceUrlAllowedList", "()Z", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public class EsimConfiguration {
    private final CarrierConfigsProvider zza;
    private final Boolean zzb;
    private final boolean zzc;

    public EsimConfiguration() {
        this(null, null, false, 7, null);
    }

    /* renamed from: getCarrierConfigsProvider, reason: from getter */
    public final CarrierConfigsProvider getZza() {
        return this.zza;
    }

    /* renamed from: getEnforceUrlAllowedList, reason: from getter */
    public final boolean getZzc() {
        return this.zzc;
    }

    /* renamed from: isCarrierConfigsOverrideEnabled, reason: from getter */
    public final Boolean getZzb() {
        return this.zzb;
    }

    public EsimConfiguration(CarrierConfigsProvider carrierConfigsProvider, Boolean bool, boolean z) {
        this.zza = carrierConfigsProvider;
        this.zzb = bool;
        this.zzc = z;
    }

    public /* synthetic */ EsimConfiguration(CarrierConfigsProvider carrierConfigsProvider, Boolean bool, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == (i & 1) ? null : carrierConfigsProvider, (i & 2) != 0 ? Boolean.TRUE : bool, z & ((i & 4) == 0));
    }
}
