package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class ppq implements Runnable {
    public final /* synthetic */ ozr i;
    public final /* synthetic */ wpq j;

    public ppq(wpq wpqVar, ozr ozrVar) {
        this.i = ozrVar;
        this.j = wpqVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.i.zzd();
        if (bkq.a()) {
            this.i.zzl().y(this);
            return;
        }
        boolean zE = this.j.e();
        this.j.c = 0L;
        if (zE) {
            this.j.d();
        }
    }
}
