package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public abstract class qra {
    public qra a;

    public void a(rra rraVar) {
        if (rraVar.d) {
            d(rraVar);
        } else {
            rraVar.a(rraVar);
        }
    }

    public abstract qra b();

    public abstract void c(rra rraVar);

    public final void d(rra rraVar) {
        if (this.a == null) {
            this.a = b();
        }
        qra qraVar = this.a;
        if (qraVar != null) {
            qraVar.c(rraVar);
        }
    }
}
