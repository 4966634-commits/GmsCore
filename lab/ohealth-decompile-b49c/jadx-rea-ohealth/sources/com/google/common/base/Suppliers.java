package com.google.common.base;

import com.google.common.base.Suppliers;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.a3d;
import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.hxl;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* loaded from: classes4.dex */
public final class Suppliers {

    public static class ExpiringMemoizingSupplier<T> implements hxl<T>, Serializable {
        private static final long serialVersionUID = 0;
        final hxl<T> delegate;
        final long durationNanos;
        volatile transient long expirationNanos;
        private transient Object lock = new Object();
        volatile transient T value;

        public ExpiringMemoizingSupplier(hxl<T> hxlVar, long j) {
            this.delegate = hxlVar;
            this.durationNanos = j;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.lock = new Object();
        }

        @Override // com.oplus.aiunit.vision.hxl
        public T get() {
            long j = this.expirationNanos;
            long jNanoTime = System.nanoTime();
            if (j == 0 || jNanoTime - j >= 0) {
                synchronized (this.lock) {
                    try {
                        if (j == this.expirationNanos) {
                            T t = this.delegate.get();
                            this.value = t;
                            long j2 = jNanoTime + this.durationNanos;
                            if (j2 == 0) {
                                j2 = 1;
                            }
                            this.expirationNanos = j2;
                            return t;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) a3d.a(this.value);
        }

        public String toString() {
            return "Suppliers.memoizeWithExpiration(" + this.delegate + Consistents.SPLIT_DOS + this.durationNanos + ", NANOS)";
        }
    }

    public static class MemoizingSupplier<T> implements hxl<T>, Serializable {
        private static final long serialVersionUID = 0;
        final hxl<T> delegate;
        volatile transient boolean initialized;
        private transient Object lock = new Object();
        transient T value;

        public MemoizingSupplier(hxl<T> hxlVar) {
            this.delegate = (hxl) jse.s(hxlVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.lock = new Object();
        }

        @Override // com.oplus.aiunit.vision.hxl
        public T get() {
            if (!this.initialized) {
                synchronized (this.lock) {
                    try {
                        if (!this.initialized) {
                            T t = this.delegate.get();
                            this.value = t;
                            this.initialized = true;
                            return t;
                        }
                    } finally {
                    }
                }
            }
            return (T) a3d.a(this.value);
        }

        public String toString() {
            Object obj;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (this.initialized) {
                obj = "<supplier that returned " + this.value + ">";
            } else {
                obj = this.delegate;
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    public static class SupplierComposition<F, T> implements hxl<T>, Serializable {
        private static final long serialVersionUID = 0;
        final f98<? super F, T> function;
        final hxl<F> supplier;

        public SupplierComposition(f98<? super F, T> f98Var, hxl<F> hxlVar) {
            this.function = (f98) jse.s(f98Var);
            this.supplier = (hxl) jse.s(hxlVar);
        }

        public boolean equals(Object obj) {
            if (obj instanceof SupplierComposition) {
                SupplierComposition supplierComposition = (SupplierComposition) obj;
                if (this.function.equals(supplierComposition.function) && this.supplier.equals(supplierComposition.supplier)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.hxl
        public T get() {
            return this.function.apply(this.supplier.get());
        }

        public int hashCode() {
            return jcd.b(this.function, this.supplier);
        }

        public String toString() {
            return "Suppliers.compose(" + this.function + Consistents.SPLIT_DOS + this.supplier + ")";
        }
    }

    public enum SupplierFunctionImpl implements f98 {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Suppliers.supplierFunction()";
        }

        @Override // com.oplus.aiunit.vision.f98
        public Object apply(hxl<Object> hxlVar) {
            return hxlVar.get();
        }
    }

    public static class SupplierOfInstance<T> implements hxl<T>, Serializable {
        private static final long serialVersionUID = 0;
        final T instance;

        public SupplierOfInstance(T t) {
            this.instance = t;
        }

        public boolean equals(Object obj) {
            if (obj instanceof SupplierOfInstance) {
                return jcd.a(this.instance, ((SupplierOfInstance) obj).instance);
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.hxl
        public T get() {
            return this.instance;
        }

        public int hashCode() {
            return jcd.b(this.instance);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.instance + ")";
        }
    }

    public static class ThreadSafeSupplier<T> implements hxl<T>, Serializable {
        private static final long serialVersionUID = 0;
        final hxl<T> delegate;

        public ThreadSafeSupplier(hxl<T> hxlVar) {
            this.delegate = (hxl) jse.s(hxlVar);
        }

        @Override // com.oplus.aiunit.vision.hxl
        public T get() {
            T t;
            synchronized (this.delegate) {
                t = this.delegate.get();
            }
            return t;
        }

        public String toString() {
            return "Suppliers.synchronizedSupplier(" + this.delegate + ")";
        }
    }

    public static class a<T> implements hxl<T> {
        public static final hxl<Void> l = new hxl() { // from class: com.oplus.aiunit.vision.ixl
            @Override // com.oplus.aiunit.vision.hxl
            public final Object get() {
                return Suppliers.a.a();
            }
        };
        public final Object i = new Object();
        public volatile hxl<T> j;
        public T k;

        public a(hxl<T> hxlVar) {
            this.j = (hxl) jse.s(hxlVar);
        }

        public static /* synthetic */ Void a() {
            throw new IllegalStateException();
        }

        @Override // com.oplus.aiunit.vision.hxl
        public T get() {
            hxl<T> hxlVar = this.j;
            hxl<T> hxlVar2 = (hxl<T>) l;
            if (hxlVar != hxlVar2) {
                synchronized (this.i) {
                    try {
                        if (this.j != hxlVar2) {
                            T t = this.j.get();
                            this.k = t;
                            this.j = hxlVar2;
                            return t;
                        }
                    } finally {
                    }
                }
            }
            return (T) a3d.a(this.k);
        }

        public String toString() {
            Object obj = this.j;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (obj == l) {
                obj = "<supplier that returned " + this.k + ">";
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    public static <T> hxl<T> a(hxl<T> hxlVar) {
        return ((hxlVar instanceof a) || (hxlVar instanceof MemoizingSupplier)) ? hxlVar : hxlVar instanceof Serializable ? new MemoizingSupplier(hxlVar) : new a(hxlVar);
    }

    public static <T> hxl<T> b(T t) {
        return new SupplierOfInstance(t);
    }
}
