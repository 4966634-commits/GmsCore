package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzexu {
    private final Bitmap zza;
    private final boolean zzb;

    public zzexu(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.zza = bitmap;
        this.zzb = z;
    }

    public final Bitmap zza() {
        return this.zza;
    }

    public final boolean zzb() {
        return this.zzb;
    }
}
