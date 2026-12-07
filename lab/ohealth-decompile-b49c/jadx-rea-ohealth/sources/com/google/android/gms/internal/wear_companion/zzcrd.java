package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.Wearable;
import com.google.android.gms.wearable.WifiClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcrd implements zzjsm {
    private final zzcqw zza;
    private final zzjss zzb;

    private zzcrd(zzcqw zzcqwVar, zzjss zzjssVar) {
        this.zza = zzcqwVar;
        this.zzb = zzjssVar;
    }

    public static zzcrd zzc(zzcqw zzcqwVar, zzjss zzjssVar) {
        return new zzcrd(zzcqwVar, zzjssVar);
    }

    public static WifiClient zzd(zzcqw zzcqwVar, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WifiClient wifiClient = Wearable.getWifiClient(context);
        Intrinsics.checkNotNullExpressionValue(wifiClient, "getWifiClient(...)");
        zzjsr.zzb(wifiClient);
        return wifiClient;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final WifiClient zzb() {
        return zzd(this.zza, (Context) this.zzb.zzb());
    }
}
