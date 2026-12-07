package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class gor implements Runnable {
    public final /* synthetic */ boolean i;
    public final /* synthetic */ pnr j;

    public gor(pnr pnrVar, boolean z) {
        this.i = z;
        this.j = pnrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.a.F(this.i);
    }
}
