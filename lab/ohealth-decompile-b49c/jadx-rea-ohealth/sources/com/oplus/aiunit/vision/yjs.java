package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.mlkit_vision_common.zziv;

/* loaded from: classes3.dex */
public final class yjs {
    @WorkerThread
    public static void a(ois oisVar, int i, int i2, long j, int i3, int i4, int i5, int i6) {
        oisVar.c(b(i, i2, j, i3, i4, i5, i6), zziv.INPUT_IMAGE_CONSTRUCTION);
    }

    public static ujs b(int i, int i2, long j, int i3, int i4, int i5, int i6) {
        return new ujs(i, i2, i5, i3, i4, SystemClock.elapsedRealtime() - j, i6);
    }
}
