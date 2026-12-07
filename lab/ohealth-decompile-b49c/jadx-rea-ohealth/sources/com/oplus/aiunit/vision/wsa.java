package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class wsa<T> implements w2f<Set<T>> {
    public volatile Set<T> b = null;
    public volatile Set<w2f<T>> a = Collections.newSetFromMap(new ConcurrentHashMap());

    public wsa(Collection<w2f<T>> collection) {
        this.a.addAll(collection);
    }

    public static wsa<?> b(Collection<w2f<?>> collection) {
        return new wsa<>((Set) collection);
    }

    public synchronized void a(w2f<T> w2fVar) {
        try {
            if (this.b == null) {
                this.a.add(w2fVar);
            } else {
                this.b.add(w2fVar.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.w2f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        if (this.b == null) {
            synchronized (this) {
                try {
                    if (this.b == null) {
                        this.b = Collections.newSetFromMap(new ConcurrentHashMap());
                        d();
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.b);
    }

    public final synchronized void d() {
        try {
            Iterator<w2f<T>> it = this.a.iterator();
            while (it.hasNext()) {
                this.b.add(it.next().get());
            }
            this.a = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
