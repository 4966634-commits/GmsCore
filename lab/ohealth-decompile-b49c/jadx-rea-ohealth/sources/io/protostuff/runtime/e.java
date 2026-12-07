package io.protostuff.runtime;

import io.protostuff.runtime.a;
import io.protostuff.runtime.i;

/* loaded from: classes12.dex */
public abstract class e<T> implements i.a {
    public final IdStrategy i;
    public final a.b j;

    public e(IdStrategy idStrategy) {
        this.i = idStrategy;
        this.j = new a.p(idStrategy, a.a, this);
    }

    public i a(Class<?> cls, IdStrategy idStrategy, i.b bVar) {
        return new a.p(idStrategy, bVar, this);
    }
}
