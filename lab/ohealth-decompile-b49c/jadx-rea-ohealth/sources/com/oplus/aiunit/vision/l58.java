package com.oplus.aiunit.vision;

import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Set;

/* loaded from: classes4.dex */
public abstract class l58<E> extends w48<E> implements Set<E> {
    @Override // com.oplus.aiunit.vision.w48, com.oplus.aiunit.vision.j58
    public abstract Set<E> delegate();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean standardEquals(Object obj) {
        return Sets.a(this, obj);
    }

    public int standardHashCode() {
        return Sets.d(this);
    }

    @Override // com.oplus.aiunit.vision.w48
    public boolean standardRemoveAll(Collection<?> collection) {
        return Sets.l(this, (Collection) jse.s(collection));
    }
}
