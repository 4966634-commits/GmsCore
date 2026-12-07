package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.WorkerThread;
import kotlin.jvm.internal.Intrinsics;

@WorkerThread
/* loaded from: classes3.dex */
public final class zzchg {
    public static final zzchf zza = new zzchf(null);
    private final BitmapDrawable zzb;

    public zzchg(BitmapDrawable content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.zzb = content;
    }

    @WorkerThread
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzchg) {
            return this.zzb.getBitmap().sameAs(((zzchg) obj).zzb.getBitmap());
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        BitmapDrawable bitmapDrawable = this.zzb;
        new StringBuilder(bitmapDrawable.toString().length() + 2);
        bitmapDrawable.toString();
        return "CA".concat(bitmapDrawable.toString());
    }

    public final BitmapDrawable zza() {
        return this.zzb;
    }
}
