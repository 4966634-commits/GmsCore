package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class z28 implements Runnable {
    public final y28 i;
    public final long j;

    public z28(long j, y28 y28Var) {
        this.j = j;
        this.i = y28Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.i.onTimeout(this.j);
    }
}
