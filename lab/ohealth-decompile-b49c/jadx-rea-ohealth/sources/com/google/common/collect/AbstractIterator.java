package com.google.common.collect;

import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.v1o;
import com.oplus.aiunit.vision.y2d;
import java.util.NoSuchElementException;

/* loaded from: classes4.dex */
public abstract class AbstractIterator<T> extends v1o<T> {
    public State i = State.NOT_READY;
    public T j;

    public enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    public abstract T a();

    public final T b() {
        this.i = State.DONE;
        return null;
    }

    public final boolean c() {
        this.i = State.FAILED;
        this.j = a();
        if (this.i == State.DONE) {
            return false;
        }
        this.i = State.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        jse.y(this.i != State.FAILED);
        int iOrdinal = this.i.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return c();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.i = State.NOT_READY;
        T t = (T) y2d.a(this.j);
        this.j = null;
        return t;
    }
}
