package com.oplus.aiunit.vision;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class g41<V, O> implements le0<V, O> {
    public final List<gla<V>> a;

    public g41(List<gla<V>> list) {
        this.a = list;
    }

    @Override // com.oplus.aiunit.vision.le0
    public List<gla<V>> b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.le0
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
