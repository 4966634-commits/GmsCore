package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class aar implements Runnable {
    public final /* synthetic */ long i;
    public final /* synthetic */ chq j;

    public aar(chq chqVar, long j) {
        this.i = j;
        this.j = chqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.w(this.i);
    }
}
