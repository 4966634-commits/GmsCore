package com.google.android.gms.internal.wear_companion;

import java.util.Map;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzchp {
    public static final zzcho zza = new zzcho(null);
    private final zzchl zzb;

    public /* synthetic */ zzchp(zzchl zzchlVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzchlVar;
    }

    @PublishedApi
    public final /* synthetic */ zzchn zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzchn) zzjjoVarZzR;
    }

    @JvmName(name = "getPeerIdToPhotoSyncCompleteStatusMap")
    public final /* synthetic */ zzjnk zzb() {
        Map mapZzb = this.zzb.zzb();
        Intrinsics.checkNotNullExpressionValue(mapZzb, "getPeerIdToPhotoSyncCompleteStatusMap(...)");
        return new zzjnk(mapZzb);
    }

    @JvmName(name = "putPeerIdToPhotoSyncCompleteStatus")
    public final void zzc(zzjnk zzjnkVar, String key, zzchj value) {
        Intrinsics.checkNotNullParameter(zzjnkVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzc(key, value);
    }

    @JvmName(name = "removePeerIdToPhotoSyncCompleteStatus")
    public final /* synthetic */ void zzd(zzjnk zzjnkVar, String key) {
        Intrinsics.checkNotNullParameter(zzjnkVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        this.zzb.zza(key);
    }
}
