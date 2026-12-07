package io.reactivex.rxjava3.internal.functions;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.gxl;
import com.oplus.aiunit.vision.h98;
import com.oplus.aiunit.vision.i98;
import com.oplus.aiunit.vision.j98;
import com.oplus.aiunit.vision.k98;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.l3b;
import com.oplus.aiunit.vision.l98;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.vse;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* loaded from: classes12.dex */
public final class Functions {
    public static final g98<Object, Object> a = new r();
    public static final Runnable b = new n();
    public static final qr c = new k();
    public static final a04<Object> d = new l();
    public static final a04<Throwable> e = new o();
    public static final a04<Throwable> f = new w();
    public static final l3b g = new m();
    public static final vse<Object> h = new x();
    public static final vse<Object> i = new p();
    public static final gxl<Object> j = new v();
    public static final a04<ktl> k = new u();

    public enum HashSetSupplier implements gxl<Set<Object>> {
        INSTANCE;

        @Override // com.oplus.aiunit.vision.gxl
        public Set<Object> get() {
            return new HashSet();
        }
    }

    public enum NaturalComparator implements Comparator<Object> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    public static final class a<T> implements a04<T> {
        public final qr i;

        public a(qr qrVar) {
            this.i = qrVar;
        }

        @Override // com.oplus.aiunit.vision.a04
        public void accept(T t) throws Throwable {
            this.i.run();
        }
    }

    public static final class b<T1, T2, R> implements g98<Object[], R> {
        public final mk1<? super T1, ? super T2, ? extends R> i;

        public b(mk1<? super T1, ? super T2, ? extends R> mk1Var) {
            this.i = mk1Var;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 2) {
                return this.i.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    public static final class c<T1, T2, T3, R> implements g98<Object[], R> {
        public final h98<T1, T2, T3, R> i;

        public c(h98<T1, T2, T3, R> h98Var) {
            this.i = h98Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 3) {
                return (R) this.i.a(objArr[0], objArr[1], objArr[2]);
            }
            throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
        }
    }

    public static final class d<T1, T2, T3, T4, R> implements g98<Object[], R> {
        public final i98<T1, T2, T3, T4, R> i;

        public d(i98<T1, T2, T3, T4, R> i98Var) {
            this.i = i98Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 4) {
                return (R) this.i.a(objArr[0], objArr[1], objArr[2], objArr[3]);
            }
            throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
        }
    }

    public static final class e<T1, T2, T3, T4, T5, R> implements g98<Object[], R> {
        public final j98<T1, T2, T3, T4, T5, R> i;

        public e(j98<T1, T2, T3, T4, T5, R> j98Var) {
            this.i = j98Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 5) {
                return (R) this.i.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
        }
    }

    public static final class f<T1, T2, T3, T4, T5, T6, R> implements g98<Object[], R> {
        public final k98<T1, T2, T3, T4, T5, T6, R> i;

        public f(k98<T1, T2, T3, T4, T5, T6, R> k98Var) {
            this.i = k98Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 6) {
                return (R) this.i.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
            }
            throw new IllegalArgumentException("Array of size 6 expected but got " + objArr.length);
        }
    }

    public static final class g<T1, T2, T3, T4, T5, T6, T7, R> implements g98<Object[], R> {
        public final l98<T1, T2, T3, T4, T5, T6, T7, R> i;

        public g(l98<T1, T2, T3, T4, T5, T6, T7, R> l98Var) {
            this.i = l98Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 7) {
                return (R) this.i.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
            }
            throw new IllegalArgumentException("Array of size 7 expected but got " + objArr.length);
        }
    }

    public static final class h<T> implements gxl<List<T>> {
        public final int i;

        public h(int i) {
            this.i = i;
        }

        @Override // com.oplus.aiunit.vision.gxl
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> get() {
            return new ArrayList(this.i);
        }
    }

    public static final class i<T, U> implements g98<T, U> {
        public final Class<U> i;

        public i(Class<U> cls) {
            this.i = cls;
        }

        @Override // com.oplus.aiunit.vision.g98
        public U apply(T t) {
            return this.i.cast(t);
        }
    }

    public static final class j<T, U> implements vse<T> {
        public final Class<U> i;

        public j(Class<U> cls) {
            this.i = cls;
        }

        @Override // com.oplus.aiunit.vision.vse
        public boolean test(T t) {
            return this.i.isInstance(t);
        }
    }

    public static final class k implements qr {
        @Override // com.oplus.aiunit.vision.qr
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    public static final class l implements a04<Object> {
        @Override // com.oplus.aiunit.vision.a04
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    public static final class m implements l3b {
    }

    public static final class n implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    public static final class o implements a04<Throwable> {
        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            gfh.u(th);
        }
    }

    public static final class p implements vse<Object> {
        @Override // com.oplus.aiunit.vision.vse
        public boolean test(Object obj) {
            return false;
        }
    }

    public static final class q implements qr {
        public final Future<?> a;

        public q(Future<?> future) {
            this.a = future;
        }

        @Override // com.oplus.aiunit.vision.qr
        public void run() throws Exception {
            this.a.get();
        }
    }

    public static final class r implements g98<Object, Object> {
        @Override // com.oplus.aiunit.vision.g98
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    public static final class s<T, U> implements Callable<U>, gxl<U>, g98<T, U> {
        public final U i;

        public s(U u) {
            this.i = u;
        }

        @Override // com.oplus.aiunit.vision.g98
        public U apply(T t) {
            return this.i;
        }

        @Override // java.util.concurrent.Callable
        public U call() {
            return this.i;
        }

        @Override // com.oplus.aiunit.vision.gxl
        public U get() {
            return this.i;
        }
    }

    public static final class t<T> implements g98<List<T>, List<T>> {
        public final Comparator<? super T> i;

        public t(Comparator<? super T> comparator) {
            this.i = comparator;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> apply(List<T> list) {
            Collections.sort(list, this.i);
            return list;
        }
    }

    public static final class u implements a04<ktl> {
        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ktl ktlVar) {
            ktlVar.request(Long.MAX_VALUE);
        }
    }

    public static final class v implements gxl<Object> {
        @Override // com.oplus.aiunit.vision.gxl
        public Object get() {
            return null;
        }
    }

    public static final class w implements a04<Throwable> {
        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            gfh.u(new OnErrorNotImplementedException(th));
        }
    }

    public static final class x implements vse<Object> {
        @Override // com.oplus.aiunit.vision.vse
        public boolean test(Object obj) {
            return true;
        }
    }

    public static <T> a04<T> a(qr qrVar) {
        return new a(qrVar);
    }

    public static <T> vse<T> b() {
        return (vse<T>) h;
    }

    public static <T, U> g98<T, U> c(Class<U> cls) {
        return new i(cls);
    }

    public static <T> gxl<List<T>> d(int i2) {
        return new h(i2);
    }

    public static <T> a04<T> e() {
        return (a04<T>) d;
    }

    public static qr f(Future<?> future) {
        return new q(future);
    }

    public static <T> g98<T, T> g() {
        return (g98<T, T>) a;
    }

    public static <T, U> vse<T> h(Class<U> cls) {
        return new j(cls);
    }

    public static <T, U> g98<T, U> i(U u2) {
        return new s(u2);
    }

    public static <T> gxl<T> j(T t2) {
        return new s(t2);
    }

    public static <T> g98<List<T>, List<T>> k(Comparator<? super T> comparator) {
        return new t(comparator);
    }

    public static <T1, T2, R> g98<Object[], R> l(mk1<? super T1, ? super T2, ? extends R> mk1Var) {
        return new b(mk1Var);
    }

    public static <T1, T2, T3, R> g98<Object[], R> m(h98<T1, T2, T3, R> h98Var) {
        return new c(h98Var);
    }

    public static <T1, T2, T3, T4, R> g98<Object[], R> n(i98<T1, T2, T3, T4, R> i98Var) {
        return new d(i98Var);
    }

    public static <T1, T2, T3, T4, T5, R> g98<Object[], R> o(j98<T1, T2, T3, T4, T5, R> j98Var) {
        return new e(j98Var);
    }

    public static <T1, T2, T3, T4, T5, T6, R> g98<Object[], R> p(k98<T1, T2, T3, T4, T5, T6, R> k98Var) {
        return new f(k98Var);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> g98<Object[], R> q(l98<T1, T2, T3, T4, T5, T6, T7, R> l98Var) {
        return new g(l98Var);
    }
}
