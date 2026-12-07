package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class h6q implements Runnable {
    public final /* synthetic */ com.lifesense.plugin.ble.b.a.a i;
    public final /* synthetic */ String j;
    public final /* synthetic */ c5q k;
    public final /* synthetic */ x5q l;

    public h6q(x5q x5qVar, com.lifesense.plugin.ble.b.a.a aVar, String str, c5q c5qVar) {
        this.l = x5qVar;
        this.i = aVar;
        this.j = str;
        this.k = c5qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.l.i(this.i)) {
            this.l.n(this.j, this.k);
        } else {
            this.l.e(this.j, this.k);
        }
    }
}
