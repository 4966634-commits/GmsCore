package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class scq implements Runnable {
    public final /* synthetic */ int i;
    public final /* synthetic */ vcq j;

    public scq(vcq vcqVar, int i) {
        this.i = i;
        Objects.requireNonNull(vcqVar);
        this.j = vcqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.I(this.i);
    }
}
