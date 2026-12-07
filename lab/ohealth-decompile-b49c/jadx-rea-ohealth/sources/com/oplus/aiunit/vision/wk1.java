package com.oplus.aiunit.vision;

import com.google.zxing.NotFoundException;

/* loaded from: classes.dex */
public abstract class wk1 {
    public final j6b a;

    public wk1(j6b j6bVar) {
        this.a = j6bVar;
    }

    public abstract wk1 a(j6b j6bVar);

    public abstract xl1 b() throws NotFoundException;

    public abstract ul1 c(int i, ul1 ul1Var) throws NotFoundException;

    public final int d() {
        return this.a.a();
    }

    public final j6b e() {
        return this.a;
    }

    public final int f() {
        return this.a.d();
    }
}
