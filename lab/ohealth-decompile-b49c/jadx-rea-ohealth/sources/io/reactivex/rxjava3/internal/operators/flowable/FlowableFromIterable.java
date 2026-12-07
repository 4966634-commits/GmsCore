package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.cr3;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class FlowableFromIterable<T> extends f28<T> {
    public final Iterable<? extends T> j;

    public static abstract class BaseRangeSubscription<T> extends BasicQueueSubscription<T> {
        private static final long serialVersionUID = -2252972430506210021L;
        volatile boolean cancelled;
        Iterator<? extends T> iterator;
        boolean once;

        public BaseRangeSubscription(Iterator<? extends T> it) {
            this.iterator = it;
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, com.oplus.aiunit.vision.ktl
        public final void cancel() {
            this.cancelled = true;
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, com.oplus.aiunit.vision.sji
        public final void clear() {
            this.iterator = null;
        }

        public abstract void fastPath();

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, com.oplus.aiunit.vision.sji
        public final boolean isEmpty() {
            Iterator<? extends T> it = this.iterator;
            if (it == null) {
                return true;
            }
            if (!this.once || it.hasNext()) {
                return false;
            }
            clear();
            return true;
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, com.oplus.aiunit.vision.sji
        public final T poll() {
            Iterator<? extends T> it = this.iterator;
            if (it == null) {
                return null;
            }
            if (!this.once) {
                this.once = true;
            } else if (!it.hasNext()) {
                return null;
            }
            T next = this.iterator.next();
            Objects.requireNonNull(next, "Iterator.next() returned a null value");
            return next;
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, com.oplus.aiunit.vision.ktl
        public final void request(long j) {
            if (SubscriptionHelper.validate(j) && b01.a(this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    fastPath();
                } else {
                    slowPath(j);
                }
            }
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, com.oplus.aiunit.vision.g6f
        public final int requestFusion(int i) {
            return i & 1;
        }

        public abstract void slowPath(long j);
    }

    public static final class IteratorConditionalSubscription<T> extends BaseRangeSubscription<T> {
        private static final long serialVersionUID = -6022804456014692607L;
        final cr3<? super T> downstream;

        public IteratorConditionalSubscription(cr3<? super T> cr3Var, Iterator<? extends T> it) {
            super(it);
            this.downstream = cr3Var;
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        public void fastPath() {
            Iterator<? extends T> it = this.iterator;
            cr3<? super T> cr3Var = this.downstream;
            while (!this.cancelled) {
                try {
                    T next = it.next();
                    if (this.cancelled) {
                        return;
                    }
                    if (next == null) {
                        cr3Var.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    cr3Var.tryOnNext(next);
                    if (this.cancelled) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.cancelled) {
                                return;
                            }
                            cr3Var.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        u17.b(th);
                        cr3Var.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    u17.b(th2);
                    cr3Var.onError(th2);
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x005b, code lost:
        
            r9 = addAndGet(-r4);
         */
        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j) {
            Iterator<? extends T> it = this.iterator;
            cr3<? super T> cr3Var = this.downstream;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        j = get();
                        if (j2 == j) {
                            break;
                        }
                    } else {
                        if (this.cancelled) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.cancelled) {
                                return;
                            }
                            if (next == null) {
                                cr3Var.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            boolean zTryOnNext = cr3Var.tryOnNext(next);
                            if (this.cancelled) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.cancelled) {
                                        return;
                                    }
                                    cr3Var.onComplete();
                                    return;
                                } else if (zTryOnNext) {
                                    j2++;
                                }
                            } catch (Throwable th) {
                                u17.b(th);
                                cr3Var.onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            u17.b(th2);
                            cr3Var.onError(th2);
                            return;
                        }
                    }
                }
            } while (j != 0);
        }
    }

    public static final class IteratorSubscription<T> extends BaseRangeSubscription<T> {
        private static final long serialVersionUID = -6022804456014692607L;
        final itl<? super T> downstream;

        public IteratorSubscription(itl<? super T> itlVar, Iterator<? extends T> it) {
            super(it);
            this.downstream = itlVar;
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        public void fastPath() {
            Iterator<? extends T> it = this.iterator;
            itl<? super T> itlVar = this.downstream;
            while (!this.cancelled) {
                try {
                    T next = it.next();
                    if (this.cancelled) {
                        return;
                    }
                    if (next == null) {
                        itlVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    itlVar.onNext(next);
                    if (this.cancelled) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.cancelled) {
                                return;
                            }
                            itlVar.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        u17.b(th);
                        itlVar.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    u17.b(th2);
                    itlVar.onError(th2);
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0058, code lost:
        
            r9 = addAndGet(-r4);
         */
        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j) {
            Iterator<? extends T> it = this.iterator;
            itl<? super T> itlVar = this.downstream;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        j = get();
                        if (j2 == j) {
                            break;
                        }
                    } else {
                        if (this.cancelled) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.cancelled) {
                                return;
                            }
                            if (next == null) {
                                itlVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            itlVar.onNext(next);
                            if (this.cancelled) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.cancelled) {
                                        return;
                                    }
                                    itlVar.onComplete();
                                    return;
                                }
                                j2++;
                            } catch (Throwable th) {
                                u17.b(th);
                                itlVar.onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            u17.b(th2);
                            itlVar.onError(th2);
                            return;
                        }
                    }
                }
            } while (j != 0);
        }
    }

    public FlowableFromIterable(Iterable<? extends T> iterable) {
        this.j = iterable;
    }

    public static <T> void B(itl<? super T> itlVar, Iterator<? extends T> it) {
        try {
            if (!it.hasNext()) {
                EmptySubscription.complete(itlVar);
            } else if (itlVar instanceof cr3) {
                itlVar.onSubscribe(new IteratorConditionalSubscription((cr3) itlVar, it));
            } else {
                itlVar.onSubscribe(new IteratorSubscription(itlVar, it));
            }
        } catch (Throwable th) {
            u17.b(th);
            EmptySubscription.error(th, itlVar);
        }
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        try {
            B(itlVar, this.j.iterator());
        } catch (Throwable th) {
            u17.b(th);
            EmptySubscription.error(th, itlVar);
        }
    }
}
