package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcjn {
    public static final zzcjm zza = new zzcjm(null);
    private final Context zzb;

    public zzcjn(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.zzb = appContext;
    }

    public final Object zza(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return zza.zza(this.zzb, intent);
    }
}
