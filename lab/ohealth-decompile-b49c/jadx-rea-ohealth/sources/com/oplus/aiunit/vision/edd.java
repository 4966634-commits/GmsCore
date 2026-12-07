package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes12.dex */
public final class edd<T> extends ocd<T> {
    public final T[] i;

    public static final class a<T> extends li1<T> {
        public final bed<? super T> i;
        public final T[] j;
        public int k;
        public boolean l;
        public volatile boolean m;

        public a(bed<? super T> bedVar, T[] tArr) {
            this.i = bedVar;
            this.j = tArr;
        }

        public void a() {
            T[] tArr = this.j;
            int length = tArr.length;
            for (int i = 0; i < length && !isDisposed(); i++) {
                T t = tArr[i];
                if (t == null) {
                    this.i.onError(new NullPointerException("The element at index " + i + " is null"));
                    return;
                }
                this.i.onNext(t);
            }
            if (isDisposed()) {
                return;
            }
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.sji
        public void clear() {
            this.k = this.j.length;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.m = true;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.m;
        }

        @Override // com.oplus.aiunit.vision.sji
        public boolean isEmpty() {
            return this.k == this.j.length;
        }

        @Override // com.oplus.aiunit.vision.sji
        public T poll() {
            int i = this.k;
            T[] tArr = this.j;
            if (i == tArr.length) {
                return null;
            }
            this.k = i + 1;
            T t = tArr[i];
            Objects.requireNonNull(t, "The array element is null");
            return t;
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

    public edd(T[] tArr) {
        this.i = tArr;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        a aVar = new a(bedVar, this.i);
        bedVar.onSubscribe(aVar);
        if (aVar.l) {
            return;
        }
        aVar.a();
    }
}
