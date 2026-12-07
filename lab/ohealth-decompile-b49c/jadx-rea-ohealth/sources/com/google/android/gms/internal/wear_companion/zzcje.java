package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcje {
    private static boolean zza;

    public static final boolean zza() {
        return zza;
    }

    public static final void zzb(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        zza = zzbhw.zza(context);
    }
}
