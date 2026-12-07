package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class lyq implements Runnable {
    public final /* synthetic */ String i;
    public final /* synthetic */ long j;
    public final /* synthetic */ chq k;

    public lyq(chq chqVar, String str, long j) {
        this.i = str;
        this.j = j;
        this.k = chqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        chq.t(this.k, this.i, this.j);
    }
}
