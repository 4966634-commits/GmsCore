package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public abstract class mls extends lks {
    public boolean c;

    public mls(com.google.android.gms.measurement.internal.n nVar) {
        super(nVar);
        this.b.s0();
    }

    public final void p() {
        if (!r()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void q() {
        if (this.c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        s();
        this.b.r0();
        this.c = true;
    }

    public final boolean r() {
        return this.c;
    }

    public abstract boolean s();
}
