package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.CapabilityClient;
import com.google.android.gms.wearable.CapabilityInfo;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class zzbhy {
    private final CapabilityClient.OnCapabilityChangedListener zza = new CapabilityClient.OnCapabilityChangedListener() { // from class: com.google.android.gms.internal.wear_companion.zzbhx
        @Override // com.google.android.gms.wearable.CapabilityClient.OnCapabilityChangedListener, com.google.android.gms.wearable.CapabilityApi.CapabilityListener
        public final /* synthetic */ void onCapabilityChanged(CapabilityInfo capabilityInfo) {
            Intrinsics.checkNotNullParameter(capabilityInfo, "capabilityInfo");
            this.zza.zzb(zzbhz.zza(capabilityInfo));
        }
    };

    public final CapabilityClient.OnCapabilityChangedListener zza() {
        return this.zza;
    }

    public abstract void zzb(Set set);
}
