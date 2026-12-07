package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class cjs implements Runnable {
    public final /* synthetic */ long i;
    public final /* synthetic */ wis j;

    public cjs(wis wisVar, long j) {
        this.i = j;
        this.j = wisVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wis.x(this.j, this.i);
    }
}
