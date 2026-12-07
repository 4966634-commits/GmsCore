package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public abstract class tzr extends fzr {
    public boolean b;

    public tzr(bur burVar) {
        super(burVar);
        this.a.i();
    }

    public void j() {
    }

    public final void k() {
        if (!n()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void l() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (o()) {
            return;
        }
        this.a.M();
        this.b = true;
    }

    public final void m() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        j();
        this.a.M();
        this.b = true;
    }

    public final boolean n() {
        return this.b;
    }

    public abstract boolean o();
}
