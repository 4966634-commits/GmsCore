package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFuture;
import com.oplus.aiunit.vision.vsa;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* loaded from: classes4.dex */
public abstract class b<OutputT> extends AbstractFuture.i<OutputT> {
    public static final AbstractC0227b i;
    public static final vsa j = new vsa(b.class);
    private volatile int remaining;
    private volatile Set<Throwable> seenExceptions;

    /* renamed from: com.google.common.util.concurrent.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC0227b {
        public AbstractC0227b() {
        }
    }

    public static final class c extends AbstractC0227b {
        public final AtomicReferenceFieldUpdater<? super b<?>, ? super Set<Throwable>> a;
        public final AtomicIntegerFieldUpdater<? super b<?>> b;

        public c(AtomicReferenceFieldUpdater<? super b<?>, ? super Set<Throwable>> atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater<? super b<?>> atomicIntegerFieldUpdater) {
            super();
            this.a = atomicReferenceFieldUpdater;
            this.b = atomicIntegerFieldUpdater;
        }
    }

    public static final class d extends AbstractC0227b {
        public d() {
            super();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        AbstractC0227b dVar;
        Throwable th = null;
        Object[] objArr = 0;
        try {
            dVar = new c(AtomicReferenceFieldUpdater.newUpdater(b.class, Set.class, "seenExceptions"), AtomicIntegerFieldUpdater.newUpdater(b.class, "remaining"));
        } catch (Throwable th2) {
            dVar = new d();
            th = th2;
        }
        i = dVar;
        if (th != null) {
            j.a().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
