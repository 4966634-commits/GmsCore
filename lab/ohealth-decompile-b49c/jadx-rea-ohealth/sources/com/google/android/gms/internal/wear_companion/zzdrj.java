package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.findmydevice.FindMyDevice;
import com.google.android.gms.findmydevice.spot.SpotWearableCompanionClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdrj implements zzjsm {
    public static SpotWearableCompanionClient zza(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SpotWearableCompanionClient spotWearableCompanionClient = FindMyDevice.getSpotWearableCompanionClient(context);
        Intrinsics.checkNotNullExpressionValue(spotWearableCompanionClient, "getSpotWearableCompanionClient(...)");
        return (SpotWearableCompanionClient) zzjsr.zzb(spotWearableCompanionClient);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* bridge */ /* synthetic */ Object zzb() {
        throw null;
    }
}
