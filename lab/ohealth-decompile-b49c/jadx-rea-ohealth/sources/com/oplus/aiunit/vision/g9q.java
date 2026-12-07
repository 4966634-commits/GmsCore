package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class g9q implements Runnable {
    public final /* synthetic */ l6q i;

    public g9q(l6q l6qVar) {
        this.i = l6qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.i.e == null || this.i.e.isEmpty() || this.i.f == null) {
            return;
        }
        String str = "setting cmd timeout >> " + this.i.f.toString();
        l6q l6qVar = this.i;
        l6qVar.m(l6qVar.j(l6qVar.d, str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        l6q l6qVar2 = this.i;
        l6qVar2.x(l6qVar2.f);
        this.i.b();
    }
}
