package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class g6b<T, Y> {
    public final Map<T, a<Y>> a = new LinkedHashMap(100, 0.75f, true);
    public final long b;
    public long c;
    public long d;

    public static final class a<Y> {
        public final Y a;
        public final int b;

        public a(Y y, int i) {
            this.a = y;
            this.b = i;
        }
    }

    public g6b(long j) {
        this.b = j;
        this.c = j;
    }

    public void b() {
        m(0L);
    }

    public final void f() {
        m(this.c);
    }

    @Nullable
    public synchronized Y g(@NonNull T t) {
        a<Y> aVar;
        aVar = this.a.get(t);
        return aVar != null ? aVar.a : null;
    }

    public synchronized long h() {
        return this.c;
    }

    public int i(@Nullable Y y) {
        return 1;
    }

    public void j(@NonNull T t, @Nullable Y y) {
    }

    @Nullable
    public synchronized Y k(@NonNull T t, @Nullable Y y) {
        int i = i(y);
        long j = i;
        if (j >= this.c) {
            j(t, y);
            return null;
        }
        if (y != null) {
            this.d += j;
        }
        a<Y> aVarPut = this.a.put(t, y == null ? null : new a<>(y, i));
        if (aVarPut != null) {
            this.d -= aVarPut.b;
            if (!aVarPut.a.equals(y)) {
                j(t, aVarPut.a);
            }
        }
        f();
        return aVarPut != null ? aVarPut.a : null;
    }

    @Nullable
    public synchronized Y l(@NonNull T t) {
        a<Y> aVarRemove = this.a.remove(t);
        if (aVarRemove == null) {
            return null;
        }
        this.d -= aVarRemove.b;
        return aVarRemove.a;
    }

    public synchronized void m(long j) {
        while (this.d > j) {
            Iterator<Map.Entry<T, a<Y>>> it = this.a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.d -= value.b;
            T key = next.getKey();
            it.remove();
            j(key, value.a);
        }
    }
}
