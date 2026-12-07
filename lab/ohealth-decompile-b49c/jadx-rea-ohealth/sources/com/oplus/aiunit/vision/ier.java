package com.oplus.aiunit.vision;

import java.util.Map;

/* loaded from: classes3.dex */
public final class ier implements Map.Entry {
    public final Map.Entry i;

    public final per a() {
        return (per) this.i.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.i.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((per) this.i.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof xir) {
            return ((per) this.i.getValue()).c((xir) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
