package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class e8r {
    public final Object a;
    public final int b;

    public e8r(Object obj, int i) {
        this.a = obj;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e8r)) {
            return false;
        }
        e8r e8rVar = (e8r) obj;
        return this.a == e8rVar.a && this.b == e8rVar.b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.a) * 65535) + this.b;
    }
}
