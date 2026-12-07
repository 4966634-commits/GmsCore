package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import java.util.Collections;

/* loaded from: classes7.dex */
public class rao<K, A> extends jb1<K, A> {
    public final A i;

    public rao(uu6<A> uu6Var) {
        this(uu6Var, null);
    }

    @Override // com.oplus.aiunit.vision.jb1
    public float c() {
        return 1.0f;
    }

    @Override // com.oplus.aiunit.vision.jb1
    public A h() {
        uu6<A> uu6Var = this.e;
        A a = this.i;
        return uu6Var.b(0.0f, 0.0f, a, a, f(), f(), f());
    }

    @Override // com.oplus.aiunit.vision.jb1
    public A i(gla<K> glaVar, float f) {
        return h();
    }

    @Override // com.oplus.aiunit.vision.jb1
    public void k() {
        if (this.e != null) {
            super.k();
        }
    }

    @Override // com.oplus.aiunit.vision.jb1
    public void m(float f) {
        this.d = f;
    }

    public rao(uu6<A> uu6Var, @Nullable A a) {
        super(Collections.EMPTY_LIST);
        n(uu6Var);
        this.i = a;
    }
}
