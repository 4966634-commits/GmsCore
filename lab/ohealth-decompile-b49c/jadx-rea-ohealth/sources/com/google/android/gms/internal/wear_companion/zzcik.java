package com.google.android.gms.internal.wear_companion;

import java.util.Map;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcik {
    public static final zzcij zza = new zzcij(null);
    private final zzcig zzb;

    public /* synthetic */ zzcik(zzcig zzcigVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzcigVar;
    }

    @PublishedApi
    public final /* synthetic */ zzcii zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzcii) zzjjoVarZzR;
    }

    @JvmName(name = "getPeerIdToTimeSyncStatusMap")
    public final /* synthetic */ zzjnk zzb() {
        Map mapZza = this.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(mapZza, "getPeerIdToTimeSyncStatusMap(...)");
        return new zzjnk(mapZza);
    }

    @JvmName(name = "putPeerIdToTimeSyncStatus")
    public final void zzc(zzjnk zzjnkVar, String key, zzcic value) {
        Intrinsics.checkNotNullParameter(zzjnkVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzb(key, value);
    }
}
