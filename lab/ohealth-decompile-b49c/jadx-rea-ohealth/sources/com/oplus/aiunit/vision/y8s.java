package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class y8s implements Runnable {
    public final /* synthetic */ com.google.android.gms.measurement.internal.b i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h j;

    public y8s(com.google.android.gms.measurement.internal.h hVar, com.google.android.gms.measurement.internal.b bVar) {
        this.i = bVar;
        this.j = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        if (!this.j.e().v(this.i)) {
            this.j.zzj().E().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(this.i.a()));
            return;
        }
        this.j.zzj().F().b("Setting DMA consent. consent", this.i);
        if (this.j.b().o(cuq.M0) && this.j.o().d0()) {
            this.j.o().Y();
        } else {
            this.j.o().P(false);
        }
    }
}
