package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class itc extends d71 implements tk6 {
    public htc h;

    public itc() {
    }

    public htc o() {
        return this.h;
    }

    public void p(htc htcVar) {
        this.h = htcVar;
        if (htcVar != null) {
            j(htcVar.k());
            h(htcVar.j());
            f(htcVar.g());
            c(htcVar.f());
            d(htcVar.d());
            b(htcVar.e());
        }
    }

    public itc q(ff3 ff3Var) {
        itc itcVar = new itc(this);
        itcVar.h = new htc(itcVar.o(), ff3Var);
        return itcVar;
    }

    public itc(htc htcVar) {
        p(htcVar);
    }

    public itc(itc itcVar) {
        super(itcVar);
        this.h = itcVar.h;
    }
}
