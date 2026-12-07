package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import java.util.Collections;

/* loaded from: classes9.dex */
public class sao<K, A> extends ib1<K, A> {
    public final A i;

    public sao(y5b<A> y5bVar) {
        this(y5bVar, null);
    }

    @Override // com.oplus.aiunit.vision.ib1
    public float c() {
        return 1.0f;
    }

    @Override // com.oplus.aiunit.vision.ib1
    public A h() {
        y5b<A> y5bVar = this.e;
        A a = this.i;
        return y5bVar.b(0.0f, 0.0f, a, a, f(), f(), f());
    }

    @Override // com.oplus.aiunit.vision.ib1
    public A i(hla<K> hlaVar, float f) {
        return h();
    }

    @Override // com.oplus.aiunit.vision.ib1
    public void l() {
        if (this.e != null) {
            super.l();
        }
    }

    @Override // com.oplus.aiunit.vision.ib1
    public void n(float f) {
        this.d = f;
    }

    public sao(y5b<A> y5bVar, @Nullable A a) {
        super(Collections.EMPTY_LIST);
        o(y5bVar);
        this.i = a;
    }
}
