package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class q6q implements Runnable {
    public final /* synthetic */ a5q i;
    public final /* synthetic */ String j;
    public final /* synthetic */ l5q k;

    public q6q(l5q l5qVar, a5q a5qVar, String str) {
        this.k = l5qVar;
        this.i = a5qVar;
        this.j = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.i.d() != null && (this.i.d() instanceof m3q)) {
            String str = "notify reconnect from gatt client,device=" + this.j;
            l5q l5qVar = this.k;
            l5qVar.m(l5qVar.j(this.j, str, com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
            ((m3q) this.i.d()).c(this.j);
        }
    }
}
