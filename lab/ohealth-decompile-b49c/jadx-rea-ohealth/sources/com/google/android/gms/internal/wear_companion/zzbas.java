package com.google.android.gms.internal.wear_companion;

import java.util.Map;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbas {
    public static final zzbar zza = new zzbar(null);
    private final zzbao zzb;

    public /* synthetic */ zzbas(zzbao zzbaoVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzbaoVar;
    }

    @PublishedApi
    public final /* synthetic */ zzbaq zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzbaq) zzjjoVarZzR;
    }

    @JvmName(name = "getOptionsSelectedMap")
    public final /* synthetic */ zzjnk zzb() {
        Map mapZza = this.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(mapZza, "getOptionsSelectedMap(...)");
        return new zzjnk(mapZza);
    }

    @JvmName(name = "putAllOptionsSelected")
    public final /* synthetic */ void zzc(zzjnk zzjnkVar, Map map) {
        Intrinsics.checkNotNullParameter(zzjnkVar, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        this.zzb.zzb(map);
    }
}
