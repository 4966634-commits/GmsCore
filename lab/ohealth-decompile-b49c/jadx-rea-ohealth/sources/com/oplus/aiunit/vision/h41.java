package com.oplus.aiunit.vision;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class h41<V, O> implements me0<V, O> {
    public final List<hla<V>> a;

    public h41(List<hla<V>> list) {
        this.a = list;
    }

    @Override // com.oplus.aiunit.vision.me0
    public List<hla<V>> b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.me0
    public boolean c() {
        return this.a.isEmpty() || (this.a.size() == 1 && this.a.get(0).i());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.a.toArray()));
        }
        return sb.toString();
    }
}
