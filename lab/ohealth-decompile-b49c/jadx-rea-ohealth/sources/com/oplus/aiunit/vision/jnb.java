package com.oplus.aiunit.vision;

import androidx.media3.session.MediaController;

/* loaded from: classes9.dex */
public final /* synthetic */ class jnb implements Runnable {
    public final /* synthetic */ MediaController i;

    public /* synthetic */ jnb(MediaController mediaController) {
        this.i = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.i.release();
    }
}
