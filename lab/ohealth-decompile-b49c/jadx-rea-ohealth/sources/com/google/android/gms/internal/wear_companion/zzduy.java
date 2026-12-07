package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
final class zzduy {
    private final Bitmap zza;
    private final Deferred zzb;
    private final Deferred zzc;

    public zzduy(Bitmap bitmap, Deferred deferredAsset, Deferred deferredDominantColor) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(deferredAsset, "deferredAsset");
        Intrinsics.checkNotNullParameter(deferredDominantColor, "deferredDominantColor");
        this.zza = bitmap;
        this.zzb = deferredAsset;
        this.zzc = deferredDominantColor;
    }

    public final Bitmap zza() {
        return this.zza;
    }

    public final Deferred zzb() {
        return this.zzb;
    }

    public final Deferred zzc() {
        return this.zzc;
    }

    public final void zzd() {
        Job.DefaultImpls.cancel$default((Job) this.zzb, (CancellationException) null, 1, (Object) null);
        Job.DefaultImpls.cancel$default((Job) this.zzc, (CancellationException) null, 1, (Object) null);
    }

    public final Integer zze() {
        Deferred deferred = this.zzc;
        if (true != deferred.isCompleted()) {
            deferred = null;
        }
        if (deferred != null) {
            return (Integer) deferred.getCompleted();
        }
        return null;
    }
}
