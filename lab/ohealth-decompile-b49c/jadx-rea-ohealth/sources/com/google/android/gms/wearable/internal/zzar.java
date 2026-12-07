package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.CapabilityApi;
import com.google.android.gms.wearable.CapabilityInfo;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzar implements CapabilityApi.GetAllCapabilitiesResult {
    private final Status zza;
    private final Map zzb;

    public zzar(Status status, Map map) {
        this.zza = status;
        this.zzb = map;
    }

    @Override // com.google.android.gms.wearable.CapabilityApi.GetAllCapabilitiesResult
    public final Map<String, CapabilityInfo> getAllCapabilities() {
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.CapabilityApi.GetAllCapabilitiesResult, com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zza;
    }
}
