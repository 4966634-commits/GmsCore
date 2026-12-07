package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class uaq implements Runnable {
    public final /* synthetic */ paq i;

    public uaq(paq paqVar) {
        this.i = paqVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.i.d == null || this.i.d.size() == 0 || this.i.i == null || this.i.e == null) {
            return;
        }
        String str = "this event timeout >> " + this.i.e.toString();
        paq paqVar = this.i;
        paqVar.m(paqVar.j(paqVar.f, str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        this.i.i.b(this.i.e);
    }
}
