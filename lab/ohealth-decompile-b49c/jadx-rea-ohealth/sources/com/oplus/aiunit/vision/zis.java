package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import androidx.media3.exoplayer.ExoPlayer;

/* loaded from: classes3.dex */
public final class zis {
    public ijs a;
    public final /* synthetic */ wis b;

    public zis(wis wisVar) {
        this.b = wisVar;
    }

    @WorkerThread
    public final void a() {
        this.b.i();
        if (this.a != null) {
            this.b.c.removeCallbacks(this.a);
        }
        this.b.e().u.a(false);
        this.b.y(false);
    }

    @WorkerThread
    public final void b(long j) {
        this.a = new ijs(this, this.b.zzb().currentTimeMillis(), j);
        this.b.c.postDelayed(this.a, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }
}
