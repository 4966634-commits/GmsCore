package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class s94 {
    public final Executor a;
    public nkm<Void> b = mmm.f(null);
    public final Object c = new Object();
    public final ThreadLocal<Boolean> d = new ThreadLocal<>();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s94.this.d.set(Boolean.TRUE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> implements b74<Void, T> {
        public final /* synthetic */ Callable a;

        public b(Callable callable) {
            this.a = callable;
        }

        @Override // com.oplus.aiunit.vision.b74
        public T a(@NonNull nkm<Void> nkmVar) throws Exception {
            return (T) this.a.call();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class c<T> implements b74<T, Void> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.b74
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(@NonNull nkm<T> nkmVar) throws Exception {
            return null;
        }
    }

    public s94(Executor executor) {
        this.a = executor;
        executor.execute(new a());
    }

    public void b() {
        if (!e()) {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
    }

    public Executor c() {
        return this.a;
    }

    public final <T> nkm<Void> d(nkm<T> nkmVar) {
        return nkmVar.i(this.a, new c());
    }

    public final boolean e() {
        return Boolean.TRUE.equals(this.d.get());
    }

    public final <T> b74<Void, T> f(Callable<T> callable) {
        return new b(callable);
    }

    public <T> nkm<T> g(Callable<T> callable) {
        nkm<T> nkmVarI;
        synchronized (this.c) {
            nkmVarI = this.b.i(this.a, f(callable));
            this.b = d(nkmVarI);
        }
        return nkmVarI;
    }

    public <T> nkm<T> h(Callable<nkm<T>> callable) {
        nkm<T> nkmVarJ;
        synchronized (this.c) {
            nkmVarJ = this.b.j(this.a, f(callable));
            this.b = d(nkmVarJ);
        }
        return nkmVarJ;
    }
}
