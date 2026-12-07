package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSUpgradeState;

/* loaded from: classes7.dex */
public class w8q extends jgd {
    public final /* synthetic */ jgd a;
    public final /* synthetic */ mr9 b;
    public final /* synthetic */ l6q c;

    public w8q(l6q l6qVar, jgd jgdVar, mr9 mr9Var) {
        this.c = l6qVar;
        this.a = jgdVar;
        this.b = mr9Var;
    }

    @Override // com.oplus.aiunit.vision.jgd
    public void a(Object obj) {
        this.a.a(obj);
        this.c.G();
        l6q l6qVar = this.c;
        l6qVar.x(l6qVar.f);
        this.c.b();
    }

    @Override // com.oplus.aiunit.vision.jgd
    public void b(int i) {
        this.a.b(i);
        this.c.G();
        l6q l6qVar = this.c;
        l6qVar.x(l6qVar.f);
        this.c.b();
    }

    @Override // com.oplus.aiunit.vision.jgd
    public void c(String str, int i) {
        l6q l6qVar = this.c;
        l6qVar.m(l6qVar.j(str, "push onProgressUpdate=" + i + "; forDevice=" + str, com.lifesense.plugin.ble.b.a.a.Callback_Message, null, true));
        this.a.c(str, i);
    }

    @Override // com.oplus.aiunit.vision.jgd
    public void d(String str, int i, int i2) {
        l6q l6qVar = this.c;
        l6qVar.m(l6qVar.j(str, "push onStateChanged=" + i + "; forDevice=" + str + "; error=" + i2, com.lifesense.plugin.ble.b.a.a.Callback_Message, null, true));
        this.a.d(str, i, i2);
        if (LSUpgradeState.UpgradeSuccess.getValue() == i || LSUpgradeState.UpgradeFailure.getValue() == i) {
            this.c.G();
            l6q l6qVar2 = this.c;
            l6qVar2.x(l6qVar2.f);
            this.c.b();
        }
    }

    @Override // com.oplus.aiunit.vision.jgd
    public void e(String str) {
        this.a.e(str);
        this.c.G();
        l6q l6qVar = this.c;
        l6qVar.x(l6qVar.f);
        this.c.b();
    }
}
