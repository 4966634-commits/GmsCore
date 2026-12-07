package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.annotation.OpenForTesting;
import kotlin.jvm.internal.Intrinsics;

@OpenForTesting
/* loaded from: classes3.dex */
public final class zzbom {
    private static final zzbol zza = new zzbol(null);
    private static final String zzc;
    private final Context zzb;

    static {
        String strZzb = zzbne.zzb("GMSVersionChecker");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzbom(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = context;
    }
}
