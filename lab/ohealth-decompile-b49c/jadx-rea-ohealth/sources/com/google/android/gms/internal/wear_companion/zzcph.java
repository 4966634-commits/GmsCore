package com.google.android.gms.internal.wear_companion;

import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcph {
    final /* synthetic */ zzcpi zza;

    public zzcph(zzcpi zzcpiVar) {
        this.zza = zzcpiVar;
    }

    public final void zza(zzcot errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        zzcpi zzcpiVar = this.zza;
        if (zzcpiVar.zzc() || errorType != zzcot.zzb) {
            new StringBuilder(String.valueOf(errorType).length() + 13);
            Objects.toString(errorType);
            zzcpiVar.zzq("streamError- ".concat(String.valueOf(errorType)));
        }
    }
}
