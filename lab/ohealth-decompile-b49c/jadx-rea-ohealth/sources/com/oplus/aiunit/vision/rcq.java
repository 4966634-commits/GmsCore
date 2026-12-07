package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class rcq implements Runnable {
    public final /* synthetic */ vcq i;

    public rcq(vcq vcqVar) {
        Objects.requireNonNull(vcqVar);
        this.i = vcqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.i.H();
    }
}
