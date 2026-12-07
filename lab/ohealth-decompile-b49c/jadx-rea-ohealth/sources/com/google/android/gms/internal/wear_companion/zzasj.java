package com.google.android.gms.internal.wear_companion;

import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzasj {
    public static final zzasi zza = new zzasi(null);
    private final zzasg zzb;

    public /* synthetic */ zzasj(zzasg zzasgVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = zzasgVar;
    }

    @PublishedApi
    public final /* synthetic */ zzash zza() {
        zzjjo zzjjoVarZzR = this.zzb.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zzash) zzjjoVarZzR;
    }

    @JvmName(name = "setStartSession")
    public final void zzb(zzatk value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zza(value);
    }

    @JvmName(name = "setEndSession")
    public final void zzc(zzarg value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzb(value);
    }

    @JvmName(name = "setAbortSession")
    public final void zzd(zzaqq value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzc(value);
    }

    @JvmName(name = "setWatchFaceScreenshot")
    public final void zze(zzaug value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zzd(value);
    }

    @JvmName(name = "setStartTransferredSession")
    public final void zzf(zzatn value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzb.zze(value);
    }
}
