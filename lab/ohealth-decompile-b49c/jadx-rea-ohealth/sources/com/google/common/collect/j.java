package com.google.common.collect;

import com.google.common.collect.m;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.w48;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public abstract class j<E> extends w48<E> implements m<E> {
    public int add(E e, int i) {
        return delegate().add(e, i);
    }

    @Override // com.google.common.collect.m
    public int count(Object obj) {
        return delegate().count(obj);
    }

    @Override // com.oplus.aiunit.vision.w48, com.oplus.aiunit.vision.j58
    public abstract m<E> delegate();

    public Set<E> elementSet() {
        return delegate().elementSet();
    }

    public Set<m.a<E>> entrySet() {
        return delegate().entrySet();
    }

    @Override // java.util.Collection, com.google.common.collect.m
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, com.google.common.collect.m
    public int hashCode() {
        return delegate().hashCode();
    }

    public int remove(Object obj, int i) {
        return delegate().remove(obj, i);
    }

    public int setCount(E e, int i) {
        return delegate().setCount(e, i);
    }

    public boolean standardAdd(E e) {
        add(e, 1);
        return true;
    }

    @Override // com.oplus.aiunit.vision.w48
    public boolean standardAddAll(Collection<? extends E> collection) {
        return Multisets.c(this, collection);
    }

    @Override // com.oplus.aiunit.vision.w48
    public void standardClear() {
        Iterators.d(entrySet().iterator());
    }

    @Override // com.oplus.aiunit.vision.w48
    public boolean standardContains(Object obj) {
        return count(obj) > 0;
    }

    public int standardCount(Object obj) {
        for (m.a<E> aVar : entrySet()) {
            if (jcd.a(aVar.getElement(), obj)) {
                return aVar.getCount();
            }
        }
        return 0;
    }

    public boolean standardEquals(Object obj) {
        return Multisets.f(this, obj);
    }

    public int standardHashCode() {
        return entrySet().hashCode();
    }

    public Iterator<E> standardIterator() {
        return Multisets.i(this);
    }

    @Override // com.oplus.aiunit.vision.w48
    public boolean standardRemove(Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // com.oplus.aiunit.vision.w48
    public boolean standardRemoveAll(Collection<?> collection) {
        return Multisets.k(this, collection);
    }

    @Override // com.oplus.aiunit.vision.w48
    public boolean standardRetainAll(Collection<?> collection) {
        return Multisets.l(this, collection);
    }

    public int standardSetCount(E e, int i) {
        return Multisets.m(this, e, i);
    }

    public int standardSize() {
        return Multisets.j(this);
    }

    @Override // com.oplus.aiunit.vision.w48
    public String standardToString() {
        return entrySet().toString();
    }

    public boolean setCount(E e, int i, int i2) {
        return delegate().setCount(e, i, i2);
    }

    public boolean standardSetCount(E e, int i, int i2) {
        return Multisets.n(this, e, i, i2);
    }
}
