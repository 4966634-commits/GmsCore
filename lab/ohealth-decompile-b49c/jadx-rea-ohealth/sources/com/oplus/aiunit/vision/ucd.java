package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fqh;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public final class ucd<T> extends k8<T, T> {
    public final long j;
    public final TimeUnit k;
    public final fqh l;
    public final boolean m;

    public static final class a<T> implements bed<T>, io.reactivex.rxjava3.disposables.a {
        public final bed<? super T> i;
        public final long j;
        public final TimeUnit k;
        public final fqh.c l;
        public final boolean m;
        public io.reactivex.rxjava3.disposables.a n;

        /* renamed from: com.oplus.aiunit.vision.ucd$a$a, reason: collision with other inner class name */
        public final class RunnableC0570a implements Runnable {
            public RunnableC0570a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.i.onComplete();
                } finally {
                    a.this.l.dispose();
                }
            }
        }

        public final class b implements Runnable {
            public final Throwable i;

            public b(Throwable th) {
                this.i = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.i.onError(this.i);
                } finally {
                    a.this.l.dispose();
                }
            }
        }

        public final class c implements Runnable {
            public final T i;

            public c(T t) {
                this.i = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.i.onNext(this.i);
            }
        }

        public a(bed<? super T> bedVar, long j, TimeUnit timeUnit, fqh.c cVar, boolean z) {
            this.i = bedVar;
            this.j = j;
            this.k = timeUnit;
            this.l = cVar;
            this.m = z;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.n.dispose();
            this.l.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.l.isDisposed();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            this.l.schedule(new RunnableC0570a(), this.j, this.k);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            this.l.schedule(new b(th), this.m ? this.j : 0L, this.k);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            this.l.schedule(new c(t), this.j, this.k);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.n, aVar)) {
                this.n = aVar;
                this.i.onSubscribe(this);
            }
        }
    }

    public ucd(udd<T> uddVar, long j, TimeUnit timeUnit, fqh fqhVar, boolean z) {
        super(uddVar);
        this.j = j;
        this.k = timeUnit;
        this.l = fqhVar;
        this.m = z;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(new a(this.m ? bedVar : new h2i(bedVar), this.j, this.k, this.l.createWorker(), this.m));
    }
}
