package com.google.common.collect;

import com.google.common.collect.m;
import com.google.common.primitives.Ints;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.oplus.aiunit.vision.cf3;
import com.oplus.aiunit.vision.jse;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes4.dex */
abstract class AbstractMapBasedMultiset<E> extends com.google.common.collect.b<E> implements Serializable {
    private static final long serialVersionUID = 0;
    transient n<E> backingMap;
    transient long size;

    public class a extends AbstractMapBasedMultiset<E>.c<E> {
        public a() {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultiset.c
        public E b(int i) {
            return AbstractMapBasedMultiset.this.backingMap.i(i);
        }
    }

    public class b extends AbstractMapBasedMultiset<E>.c<m.a<E>> {
        public b() {
            super();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultiset.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public m.a<E> b(int i) {
            return AbstractMapBasedMultiset.this.backingMap.g(i);
        }
    }

    public abstract class c<T> implements Iterator<T> {
        public int i;
        public int j = -1;
        public int k;

        public c() {
            this.i = AbstractMapBasedMultiset.this.backingMap.e();
            this.k = AbstractMapBasedMultiset.this.backingMap.d;
        }

        public final void a() {
            if (AbstractMapBasedMultiset.this.backingMap.d != this.k) {
                throw new ConcurrentModificationException();
            }
        }

        public abstract T b(int i);

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.i >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tB = b(this.i);
            int i = this.i;
            this.j = i;
            this.i = AbstractMapBasedMultiset.this.backingMap.s(i);
            return tB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            cf3.e(this.j != -1);
            AbstractMapBasedMultiset.this.size -= r0.backingMap.x(this.j);
            this.i = AbstractMapBasedMultiset.this.backingMap.t(this.i, this.j);
            this.j = -1;
            this.k = AbstractMapBasedMultiset.this.backingMap.d;
        }
    }

    public AbstractMapBasedMultiset(int i) {
        this.backingMap = newBackingMap(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iH = q.h(objectInputStream);
        this.backingMap = newBackingMap(3);
        q.g(this, objectInputStream, iH);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        q.k(this, objectOutputStream);
    }

    @Override // com.google.common.collect.b, com.google.common.collect.m
    public final int add(E e, int i) {
        if (i == 0) {
            return count(e);
        }
        jse.h(i > 0, "occurrences cannot be negative: %s", i);
        int iM = this.backingMap.m(e);
        if (iM == -1) {
            this.backingMap.u(e, i);
            this.size += i;
            return 0;
        }
        int iK = this.backingMap.k(iM);
        long j = i;
        long j2 = iK + j;
        jse.j(j2 <= 2147483647L, "too many occurrences: %s", j2);
        this.backingMap.B(iM, (int) j2);
        this.size += j;
        return iK;
    }

    public void addTo(m<? super E> mVar) {
        jse.s(mVar);
        int iE = this.backingMap.e();
        while (iE >= 0) {
            mVar.add(this.backingMap.i(iE), this.backingMap.k(iE));
            iE = this.backingMap.s(iE);
        }
    }

    @Override // com.google.common.collect.b, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.backingMap.a();
        this.size = 0L;
    }

    @Override // com.google.common.collect.m
    public final int count(Object obj) {
        return this.backingMap.f(obj);
    }

    @Override // com.google.common.collect.b
    public final int distinctElements() {
        return this.backingMap.C();
    }

    @Override // com.google.common.collect.b
    public final Iterator<E> elementIterator() {
        return new a();
    }

    @Override // com.google.common.collect.b
    public final Iterator<m.a<E>> entryIterator() {
        return new b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.m
    public final Iterator<E> iterator() {
        return Multisets.i(this);
    }

    public abstract n<E> newBackingMap(int i);

    @Override // com.google.common.collect.b, com.google.common.collect.m
    public final int remove(Object obj, int i) {
        if (i == 0) {
            return count(obj);
        }
        jse.h(i > 0, "occurrences cannot be negative: %s", i);
        int iM = this.backingMap.m(obj);
        if (iM == -1) {
            return 0;
        }
        int iK = this.backingMap.k(iM);
        if (iK > i) {
            this.backingMap.B(iM, iK - i);
        } else {
            this.backingMap.x(iM);
            i = iK;
        }
        this.size -= i;
        return iK;
    }

    @Override // com.google.common.collect.b, com.google.common.collect.m
    public final int setCount(E e, int i) {
        cf3.b(i, DBDataCollection.COUNT);
        n<E> nVar = this.backingMap;
        int iV = i == 0 ? nVar.v(e) : nVar.u(e, i);
        this.size += i - iV;
        return iV;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.m
    public final int size() {
        return Ints.m(this.size);
    }

    @Override // com.google.common.collect.b, com.google.common.collect.m
    public final boolean setCount(E e, int i, int i2) {
        cf3.b(i, "oldCount");
        cf3.b(i2, "newCount");
        int iM = this.backingMap.m(e);
        if (iM == -1) {
            if (i != 0) {
                return false;
            }
            if (i2 > 0) {
                this.backingMap.u(e, i2);
                this.size += i2;
            }
            return true;
        }
        if (this.backingMap.k(iM) != i) {
            return false;
        }
        if (i2 == 0) {
            this.backingMap.x(iM);
            this.size -= i;
        } else {
            this.backingMap.B(iM, i2);
            this.size += i2 - i;
        }
        return true;
    }
}
