package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public abstract class z1q {
    public static final z1q a = new a();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final AtomicReference<z1q> c = new AtomicReference<>();

    public static class a extends z1q {
        @Override // com.oplus.aiunit.vision.z1q
        public void b() {
        }
    }

    public static class b extends z1q {
        @Override // com.oplus.aiunit.vision.z1q
        public void b() {
            Iterator it = ServiceLoader.load(a2q.class, a2q.class.getClassLoader()).iterator();
            while (it.hasNext()) {
                try {
                    a2q.f((a2q) it.next());
                } catch (ServiceConfigurationError e) {
                    if (!(e.getCause() instanceof SecurityException)) {
                        throw e;
                    }
                }
            }
        }
    }

    public static void a() {
        if (b.getAndSet(true)) {
            throw new IllegalStateException("Already initialized");
        }
        AtomicReference<z1q> atomicReference = c;
        qxe.a(atomicReference, null, new b());
        atomicReference.get().b();
    }

    public static void c(z1q z1qVar) {
        if (b.get()) {
            throw new IllegalStateException("Already initialized");
        }
        if (!qxe.a(c, null, z1qVar)) {
            throw new IllegalStateException("Initializer was already set, possibly with a default during initialization");
        }
    }

    public abstract void b();
}
