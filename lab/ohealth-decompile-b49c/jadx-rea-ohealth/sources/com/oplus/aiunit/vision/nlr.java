package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;

/* loaded from: classes3.dex */
public abstract class nlr extends p4r {
    public boolean b;

    public nlr(bur burVar) {
        super(burVar);
        this.a.i();
    }

    public final void q() {
        if (!u()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void r() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (v()) {
            return;
        }
        this.a.M();
        this.b = true;
    }

    public final void s() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        t();
        this.a.M();
        this.b = true;
    }

    @WorkerThread
    public void t() {
    }

    public final boolean u() {
        return this.b;
    }

    public abstract boolean v();
}
