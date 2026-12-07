package com.oplus.aiunit.vision;

import com.badlogic.gdx.Input;

/* loaded from: classes9.dex */
public abstract class d8 implements Input {
    public int l;
    public boolean m;
    public final jda k = new jda();
    public final boolean[] i = new boolean[256];
    public final boolean[] j = new boolean[256];

    public boolean e(int i) {
        return this.k.c(i);
    }

    public void f(int i, boolean z) {
        if (z) {
            this.k.a(i);
        } else {
            this.k.f(i);
        }
    }
}
