package com.oplus.aiunit.vision;

import java.util.AbstractCollection;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class n6r extends AbstractCollection {
    public abstract i6r a();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        a().zzs();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return a().zzx(entry.getKey(), entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return a().zzy(entry.getKey(), entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return a().zzh();
    }
}
