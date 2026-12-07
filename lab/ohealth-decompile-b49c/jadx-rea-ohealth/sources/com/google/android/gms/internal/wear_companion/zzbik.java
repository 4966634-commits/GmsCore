package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.CapabilityClient;
import com.google.android.gms.wearable.Wearable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbik implements zzjsm {
    private final zzjss zza;

    private zzbik(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbik zzc(zzjss zzjssVar) {
        return new zzbik(zzjssVar);
    }

    public static CapabilityClient zzd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CapabilityClient capabilityClient = Wearable.getCapabilityClient(context);
        Intrinsics.checkNotNullExpressionValue(capabilityClient, "getCapabilityClient(...)");
        zzjsr.zzb(capabilityClient);
        return capabilityClient;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final CapabilityClient zzb() {
        return zzd((Context) this.zza.zzb());
    }
}
