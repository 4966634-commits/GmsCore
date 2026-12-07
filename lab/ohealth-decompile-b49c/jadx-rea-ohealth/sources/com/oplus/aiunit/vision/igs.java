package com.oplus.aiunit.vision;

import android.content.ComponentName;

/* loaded from: classes3.dex */
public final class igs implements Runnable {
    public final /* synthetic */ ComponentName i;
    public final /* synthetic */ ags j;

    public igs(ags agsVar, ComponentName componentName) {
        this.i = componentName;
        this.j = agsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xcs.I(this.j.k, this.i);
    }
}
