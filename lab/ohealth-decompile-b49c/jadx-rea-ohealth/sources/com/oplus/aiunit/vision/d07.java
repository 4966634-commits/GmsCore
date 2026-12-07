package com.oplus.aiunit.vision;

import androidx.annotation.GuardedBy;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class d07 implements jtl, k4f {

    @GuardedBy("this")
    public final Map<Class<?>, ConcurrentHashMap<h07<Object>, Executor>> a = new HashMap();

    @GuardedBy("this")
    public Queue<a07<?>> b = new ArrayDeque();
    public final Executor c;

    public d07(Executor executor) {
        this.c = executor;
    }

    @Override // com.oplus.aiunit.vision.jtl
    public <T> void a(Class<T> cls, h07<? super T> h07Var) {
        c(cls, this.c, h07Var);
    }

    @Override // com.oplus.aiunit.vision.jtl
    public synchronized <T> void b(Class<T> cls, h07<? super T> h07Var) {
        kse.b(cls);
        kse.b(h07Var);
        if (this.a.containsKey(cls)) {
            ConcurrentHashMap<h07<Object>, Executor> concurrentHashMap = this.a.get(cls);
            concurrentHashMap.remove(h07Var);
            if (concurrentHashMap.isEmpty()) {
                this.a.remove(cls);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jtl
    public synchronized <T> void c(Class<T> cls, Executor executor, h07<? super T> h07Var) {
        try {
            kse.b(cls);
            kse.b(h07Var);
            kse.b(executor);
            if (!this.a.containsKey(cls)) {
                this.a.put(cls, new ConcurrentHashMap<>());
            }
            this.a.get(cls).put(h07Var, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void e() {
        Queue<a07<?>> queue;
        synchronized (this) {
            try {
                queue = this.b;
                if (queue != null) {
                    this.b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator<a07<?>> it = queue.iterator();
            while (it.hasNext()) {
                g(it.next());
            }
        }
    }

    public final synchronized Set<Map.Entry<h07<Object>, Executor>> f(a07<?> a07Var) {
        ConcurrentHashMap<h07<Object>, Executor> concurrentHashMap;
        try {
            concurrentHashMap = this.a.get(a07Var.b());
        } catch (Throwable th) {
            throw th;
        }
        return concurrentHashMap == null ? Collections.EMPTY_SET : concurrentHashMap.entrySet();
    }

    public void g(final a07<?> a07Var) {
        kse.b(a07Var);
        synchronized (this) {
            try {
                Queue<a07<?>> queue = this.b;
                if (queue != null) {
                    queue.add(a07Var);
                    return;
                }
                for (final Map.Entry<h07<Object>, Executor> entry : f(a07Var)) {
                    entry.getValue().execute(new Runnable() { // from class: com.oplus.aiunit.vision.c07
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((h07) entry.getKey()).a(a07Var);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
