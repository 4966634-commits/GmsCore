package io.reactivex.rxjava3.processors;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.pl0;
import com.oplus.aiunit.vision.r28;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
public final class BehaviorProcessor<T> extends r28<T> {

    public static final class BehaviorSubscription<T> extends AtomicLong implements ktl, pl0.a<Object> {
        private static final long serialVersionUID = 3293175281126227086L;
        volatile boolean cancelled;
        final itl<? super T> downstream;
        boolean emitting;
        boolean fastPath;
        long index;
        boolean next;
        pl0<Object> queue;
        final BehaviorProcessor<T> state;

        public BehaviorSubscription(itl<? super T> itlVar, BehaviorProcessor<T> behaviorProcessor) {
            this.downstream = itlVar;
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            throw null;
        }

        public void emitFirst() {
            if (this.cancelled) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.cancelled) {
                        return;
                    }
                    if (!this.next) {
                        throw null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void emitLoop() {
            pl0<Object> pl0Var;
            while (!this.cancelled) {
                synchronized (this) {
                    try {
                        pl0Var = this.queue;
                        if (pl0Var == null) {
                            this.emitting = false;
                            return;
                        }
                        this.queue = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                pl0Var.d(this);
            }
        }

        public void emitNext(Object obj, long j) {
            if (this.cancelled) {
                return;
            }
            if (!this.fastPath) {
                synchronized (this) {
                    try {
                        if (this.cancelled) {
                            return;
                        }
                        if (this.index == j) {
                            return;
                        }
                        if (this.emitting) {
                            pl0<Object> pl0Var = this.queue;
                            if (pl0Var == null) {
                                pl0Var = new pl0<>(4);
                                this.queue = pl0Var;
                            }
                            pl0Var.c(obj);
                            return;
                        }
                        this.next = true;
                        this.fastPath = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            test(obj);
        }

        public boolean isFull() {
            return get() == 0;
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                b01.a(this, j);
            }
        }

        @Override // com.oplus.aiunit.vision.pl0.a, com.oplus.aiunit.vision.vse
        public boolean test(Object obj) {
            if (this.cancelled) {
                return true;
            }
            if (NotificationLite.isComplete(obj)) {
                this.downstream.onComplete();
                return true;
            }
            if (NotificationLite.isError(obj)) {
                this.downstream.onError(NotificationLite.getError(obj));
                return true;
            }
            long j = get();
            if (j == 0) {
                cancel();
                this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                return true;
            }
            this.downstream.onNext((Object) NotificationLite.getValue(obj));
            if (j == Long.MAX_VALUE) {
                return false;
            }
            decrementAndGet();
            return false;
        }
    }
}
