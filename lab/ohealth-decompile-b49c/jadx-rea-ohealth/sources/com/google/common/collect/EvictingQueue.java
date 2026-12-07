package com.google.common.collect;

import com.oplus.aiunit.vision.gha;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.k58;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

/* loaded from: classes4.dex */
public final class EvictingQueue<E> extends k58<E> implements Serializable {
    private static final long serialVersionUID = 0;
    private final Queue<E> delegate;
    final int maxSize;

    private EvictingQueue(int i) {
        jse.h(i >= 0, "maxSize (%s) must >= 0", i);
        this.delegate = new ArrayDeque(i);
        this.maxSize = i;
    }

    public static <E> EvictingQueue<E> create(int i) {
        return new EvictingQueue<>(i);
    }

    @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Queue
    public boolean add(E e) {
        jse.s(e);
        if (this.maxSize == 0) {
            return true;
        }
        if (size() == this.maxSize) {
            this.delegate.remove();
        }
        this.delegate.add(e);
        return true;
    }

    @Override // com.oplus.aiunit.vision.w48, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size();
        if (size < this.maxSize) {
            return standardAddAll(collection);
        }
        clear();
        return gha.a(this, gha.n(collection, size - this.maxSize));
    }

    @Override // com.oplus.aiunit.vision.k58, java.util.Queue
    public boolean offer(E e) {
        return add(e);
    }

    public int remainingCapacity() {
        return this.maxSize - size();
    }

    @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return super.toArray();
    }

    @Override // com.oplus.aiunit.vision.k58, com.oplus.aiunit.vision.w48, com.oplus.aiunit.vision.j58
    public Queue<E> delegate() {
        return this.delegate;
    }
}
