package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class gdd<T> extends ocd<T> {
    public final Iterable<? extends T> i;

    public static final class a<T> extends li1<T> {
        public final bed<? super T> i;
        public final Iterator<? extends T> j;
        public volatile boolean k;
        public boolean l;
        public boolean m;
        public boolean n;

        public a(bed<? super T> bedVar, Iterator<? extends T> it) {
            this.i = bedVar;
            this.j = it;
        }

        public void a() {
            while (!isDisposed()) {
                try {
                    T next = this.j.next();
                    Objects.requireNonNull(next, "The iterator returned a null value");
                    this.i.onNext(next);
                    if (isDisposed()) {
                        return;
                    }
                    try {
                        if (!this.j.hasNext()) {
                            if (isDisposed()) {
                                return;
                            }
                            this.i.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        u17.b(th);
                        this.i.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    u17.b(th2);
                    this.i.onError(th2);
                    return;
                }
            }
        }

        @Override // com.oplus.aiunit.vision.sji
        public void clear() {
            this.m = true;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.k = true;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.k;
        }

        @Override // com.oplus.aiunit.vision.sji
        public boolean isEmpty() {
            return this.m;
        }

        @Override // com.oplus.aiunit.vision.sji
        public T poll() {
            if (this.m) {
                return null;
            }
            if (!this.n) {
                this.n = true;
            } else if (!this.j.hasNext()) {
                this.m = true;
                return null;
            }
            T next = this.j.next();
            Objects.requireNonNull(next, "The iterator returned a null value");
            return next;
        }

        @Override // com.oplus.aiunit.vision.g6f
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.l = true;
            return 1;
        }
    }

    public gdd(Iterable<? extends T> iterable) {
        this.i = iterable;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        try {
            Iterator<? extends T> it = this.i.iterator();
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.complete(bedVar);
                    return;
                }
                a aVar = new a(bedVar, it);
                bedVar.onSubscribe(aVar);
                if (aVar.l) {
                    return;
                }
                aVar.a();
            } catch (Throwable th) {
                u17.b(th);
                EmptyDisposable.error(th, bedVar);
            }
        } catch (Throwable th2) {
            u17.b(th2);
            EmptyDisposable.error(th2, bedVar);
        }
    }
}
