package com.oplus.aiunit.vision;

import java.util.Map;

/* loaded from: classes3.dex */
public final class h6s<K> implements Map.Entry<K, Object> {
    public Map.Entry<K, z5s> i;

    public final z5s a() {
        return this.i.getValue();
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.i.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.i.getValue() == null) {
            return null;
        }
        throw new NoSuchMethodError();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof jas) {
            return this.i.getValue().b((jas) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    public h6s(Map.Entry<K, z5s> entry) {
        this.i = entry;
    }
}
