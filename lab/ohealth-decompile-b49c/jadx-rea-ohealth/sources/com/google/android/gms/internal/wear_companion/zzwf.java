package com.google.android.gms.internal.wear_companion;

import java.util.Map;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzwf {
    public static final zzwe zza = new zzwe(null);
    private final zzwb zzb;

    public /* synthetic */ zzwf(zzwb zzwbVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzwbVar;
    }

    @PublishedApi
    public final /* synthetic */ zzwd zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzwd) zzjjoVarZzR;
    }

    @JvmName(name = "setActiveSubscriptionRequestToken")
    public final void zzb(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zza(value);
    }

    @JvmName(name = "setSessionStateList")
    public final void zzc(zzys value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzb(value);
    }

    @JvmName(name = "getMediaAssetsMap")
    public final /* synthetic */ zzjnk zzd() {
        Map mapZzd = this.zzb.zzd();
        Intrinsics.checkNotNullExpressionValue(mapZzd, "getMediaAssetsMap(...)");
        return new zzjnk(mapZzd);
    }

    @JvmName(name = "putAllMediaAssets")
    public final /* synthetic */ void zze(zzjnk zzjnkVar, Map map) {
        Intrinsics.checkNotNullParameter(zzjnkVar, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        this.zzb.zzf(map);
    }

    @JvmName(name = "setOptions")
    public final void zzf(zzwi value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzg(value);
    }

    @JvmName(name = "setLastCommandRequestToken")
    public final void zzg(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzh(value);
    }
}
