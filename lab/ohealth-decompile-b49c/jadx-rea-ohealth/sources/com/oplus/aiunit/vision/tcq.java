package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class tcq implements Runnable {
    public final /* synthetic */ ucq i;

    public tcq(ucq ucqVar) {
        Objects.requireNonNull(ucqVar);
        this.i = ucqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vcq vcqVar = this.i.a;
        vcqVar.N().disconnect(vcqVar.N().getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
