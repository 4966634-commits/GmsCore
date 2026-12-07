package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhw {
    public static final zzhv zza = new zzhv(null);
    private final zzht zzb;

    public /* synthetic */ zzhw(zzht zzhtVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzhtVar;
    }

    @PublishedApi
    public final /* synthetic */ zzhu zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzhu) zzjjoVarZzR;
    }

    @JvmName(name = "setSlotId")
    public final void zzb(zzjjr value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zza(value);
    }

    @JvmName(name = "setProviderComponentName")
    public final void zzc(zzjml value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzb(value);
    }

    @JvmName(name = "setDataType")
    public final void zzd(zzjjr value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzc(value);
    }
}
