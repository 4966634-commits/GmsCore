package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class ijs implements Runnable {
    public long i;
    public long j;
    public final /* synthetic */ zis k;

    public ijs(zis zisVar, long j, long j2) {
        this.k = zisVar;
        this.i = j;
        this.j = j2;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.k.b.zzl().y(new Runnable() { // from class: com.oplus.aiunit.vision.fjs
            @Override // java.lang.Runnable
            public final void run() {
                ijs ijsVar = this.i;
                zis zisVar = ijsVar.k;
                long j = ijsVar.i;
                long j2 = ijsVar.j;
                zisVar.b.i();
                zisVar.b.zzj().A().a("Application going to the background");
                zisVar.b.e().u.a(true);
                zisVar.b.y(true);
                if (!zisVar.b.b().O()) {
                    if (zisVar.b.b().o(cuq.J0)) {
                        zisVar.b.z(false, false, j2);
                        zisVar.b.f.e(j2);
                    } else {
                        zisVar.b.f.e(j2);
                        zisVar.b.z(false, false, j2);
                    }
                }
                zisVar.b.zzj().E().b("Application backgrounded at: timestamp_millis", Long.valueOf(j));
            }
        });
    }
}
