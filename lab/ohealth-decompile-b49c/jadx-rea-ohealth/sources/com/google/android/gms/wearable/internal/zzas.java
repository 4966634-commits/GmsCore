package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.CapabilityApi;
import com.google.android.gms.wearable.CapabilityInfo;

/* loaded from: classes3.dex */
public final class zzas implements CapabilityApi.GetCapabilityResult {
    private final CapabilityInfo zza;
    private final Status zzb;

    public zzas(Status status, CapabilityInfo capabilityInfo) {
        this.zzb = status;
        this.zza = capabilityInfo;
    }

    @Override // com.google.android.gms.wearable.CapabilityApi.GetCapabilityResult
    public final CapabilityInfo getCapability() {
        return this.zza;
    }

    @Override // com.google.android.gms.wearable.CapabilityApi.GetCapabilityResult, com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zzb;
    }
}
