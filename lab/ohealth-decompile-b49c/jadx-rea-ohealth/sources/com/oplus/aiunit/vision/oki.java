package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public final class oki<T> extends lki<T> {
    public final lli<? extends T> i;
    public final long j;
    public final TimeUnit k;
    public final fqh l;
    public final boolean m;

    public final class a implements eli<T> {
        public final SequentialDisposable i;
        public final eli<? super T> j;

        /* renamed from: com.oplus.aiunit.vision.oki$a$a, reason: collision with other inner class name */
        public final class RunnableC0547a implements Runnable {
            public final Throwable i;

            public RunnableC0547a(Throwable th) {
                this.i = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.j.onError(this.i);
            }
        }

        public final class b implements Runnable {
            public final T i;

            public b(T t) {
                this.i = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.j.onSuccess(this.i);
            }
        }

        public a(SequentialDisposable sequentialDisposable, eli<? super T> eliVar) {
            this.i = sequentialDisposable;
            this.j = eliVar;
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            SequentialDisposable sequentialDisposable = this.i;
            fqh fqhVar = oki.this.l;
            RunnableC0547a runnableC0547a = new RunnableC0547a(th);
            oki okiVar = oki.this;
            sequentialDisposable.replace(fqhVar.scheduleDirect(runnableC0547a, okiVar.m ? okiVar.j : 0L, okiVar.k));
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            this.i.replace(aVar);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            SequentialDisposable sequentialDisposable = this.i;
            fqh fqhVar = oki.this.l;
            b bVar = new b(t);
            oki okiVar = oki.this;
            sequentialDisposable.replace(fqhVar.scheduleDirect(bVar, okiVar.j, okiVar.k));
        }
    }

    public oki(lli<? extends T> lliVar, long j, TimeUnit timeUnit, fqh fqhVar, boolean z) {
        this.i = lliVar;
        this.j = j;
        this.k = timeUnit;
        this.l = fqhVar;
        this.m = z;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        eliVar.onSubscribe(sequentialDisposable);
        this.i.a(new a(sequentialDisposable, eliVar));
    }
}
