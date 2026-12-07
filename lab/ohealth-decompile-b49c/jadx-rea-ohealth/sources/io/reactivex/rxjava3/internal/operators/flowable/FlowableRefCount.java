package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class FlowableRefCount<T> extends f28<T> {

    public static final class RefConnection extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements Runnable, a04<io.reactivex.rxjava3.disposables.a> {
        private static final long serialVersionUID = -4552101107598366241L;
        boolean connected;
        boolean disconnectedEarly;
        final FlowableRefCount<?> parent;
        long subscriberCount;
        io.reactivex.rxjava3.disposables.a timer;

        public RefConnection(FlowableRefCount<?> flowableRefCount) {
        }

        @Override // java.lang.Runnable
        public void run() {
            throw null;
        }

        @Override // com.oplus.aiunit.vision.a04
        public void accept(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.replace(this, aVar);
            throw null;
        }
    }

    public static final class RefCountSubscriber<T> extends AtomicBoolean implements v28<T>, ktl {
        private static final long serialVersionUID = -7419642935409022375L;
        final RefConnection connection;
        final itl<? super T> downstream;
        final FlowableRefCount<T> parent;
        ktl upstream;

        public RefCountSubscriber(itl<? super T> itlVar, FlowableRefCount<T> flowableRefCount, RefConnection refConnection) {
            this.downstream = itlVar;
            this.connection = refConnection;
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void cancel() {
            this.upstream.cancel();
            if (compareAndSet(false, true)) {
                throw null;
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onComplete() {
            if (compareAndSet(false, true)) {
                throw null;
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                throw null;
            }
            gfh.u(th);
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
                this.upstream = ktlVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void request(long j) {
            this.upstream.request(j);
        }
    }
}
