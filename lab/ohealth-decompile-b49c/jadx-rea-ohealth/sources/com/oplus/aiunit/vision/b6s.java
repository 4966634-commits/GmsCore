package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import androidx.media3.exoplayer.ExoPlayer;

/* loaded from: classes3.dex */
public final class b6s extends wpq {
    public final /* synthetic */ com.google.android.gms.measurement.internal.h e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6s(com.google.android.gms.measurement.internal.h hVar, ozr ozrVar) {
        super(ozrVar);
        this.e = hVar;
    }

    @Override // com.oplus.aiunit.vision.wpq
    @WorkerThread
    public final void d() {
        if (this.e.a.p()) {
            this.e.r.b(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }
}
