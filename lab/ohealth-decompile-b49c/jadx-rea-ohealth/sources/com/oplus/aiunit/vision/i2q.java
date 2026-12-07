package com.oplus.aiunit.vision;

import androidx.camera.core.SafeCloseImageReaderProxy;

/* loaded from: classes.dex */
public final /* synthetic */ class i2q implements Runnable {
    public final /* synthetic */ SafeCloseImageReaderProxy i;

    @Override // java.lang.Runnable
    public final void run() {
        this.i.safeClose();
    }
}
