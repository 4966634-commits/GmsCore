package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class tis implements Runnable {
    public final /* synthetic */ long i;
    public final /* synthetic */ wis j;

    public tis(wis wisVar, long j) {
        this.i = j;
        this.j = wisVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wis.D(this.j, this.i);
    }
}
