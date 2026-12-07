package com.oplus.aiunit.vision;

import android.os.Bundle;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class isq implements Runnable {
    public final /* synthetic */ sta i;
    public final /* synthetic */ String j;
    public final /* synthetic */ czq k;

    public isq(czq czqVar, sta staVar, String str) {
        this.i = staVar;
        this.j = str;
        Objects.requireNonNull(czqVar);
        this.k = czqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        czq czqVar = this.k;
        if (czqVar.k() > 0) {
            sta staVar = this.i;
            if (czqVar.l() != null) {
                bundle = czqVar.l().getBundle(this.j);
            } else {
                bundle = null;
            }
            staVar.f(bundle);
        }
        if (czqVar.k() >= 2) {
            this.i.j();
        }
        if (czqVar.k() >= 3) {
            this.i.h();
        }
        if (czqVar.k() >= 4) {
            this.i.k();
        }
        if (czqVar.k() >= 5) {
            this.i.g();
        }
    }
}
