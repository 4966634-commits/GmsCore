package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.media.MediaRouter;
import androidx.core.view.GravityCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeku {
    private final MediaRouter zza;

    public zzeku(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zza = (MediaRouter) context.getSystemService(MediaRouter.class);
    }

    public final void zza(int i, MediaRouter.Callback cb, int i2) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.zza.addCallback(GravityCompat.START, cb, 2);
    }

    public final void zzb(MediaRouter.Callback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.zza.removeCallback(cb);
    }
}
