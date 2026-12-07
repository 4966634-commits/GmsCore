package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.vv6;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
final class FlowableGenerate$GeneratorSubscription<T, S> extends AtomicLong implements vv6<T>, ktl {
    private static final long serialVersionUID = 7565982551505011832L;
    volatile boolean cancelled;
    final a04<? super S> disposeState;
    final itl<? super T> downstream;
    final mk1<S, ? super vv6<T>, S> generator;
    boolean hasNext;
    S state;
    boolean terminate;

    public FlowableGenerate$GeneratorSubscription(itl<? super T> itlVar, mk1<S, ? super vv6<T>, S> mk1Var, a04<? super S> a04Var, S s) {
        this.downstream = itlVar;
        this.generator = mk1Var;
        this.disposeState = a04Var;
        this.state = s;
    }

    private void dispose(S s) {
        try {
            this.disposeState.accept(s);
        } catch (Throwable th) {
            u17.b(th);
            gfh.u(th);
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        if (b01.a(this, 1L) == 0) {
            S s = this.state;
            this.state = null;
            dispose(s);
        }
    }

    @Override // com.oplus.aiunit.vision.vv6
    public void onComplete() {
        if (this.terminate) {
            return;
        }
        this.terminate = true;
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.vv6
    public void onError(Throwable th) {
        if (this.terminate) {
            gfh.u(th);
            return;
        }
        if (th == null) {
            th = ExceptionHelper.b("onError called with a null Throwable.");
        }
        this.terminate = true;
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.vv6
    public void onNext(T t) {
        if (this.terminate) {
            return;
        }
        if (this.hasNext) {
            onError(new IllegalStateException("onNext already called in this generate turn"));
        } else if (t == null) {
            onError(ExceptionHelper.b("onNext called with a null value."));
        } else {
            this.hasNext = true;
            this.downstream.onNext(t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
    
        r9.state = r0;
        r10 = addAndGet(-r4);
     */
    @Override // com.oplus.aiunit.vision.ktl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void request(long j) {
        if (SubscriptionHelper.validate(j) && b01.a(this, j) == 0) {
            S sApply = this.state;
            mk1<S, ? super vv6<T>, S> mk1Var = this.generator;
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
                            this.state = null;
                            dispose(sApply);
                            return;
                        }
                        this.hasNext = false;
                        try {
                            sApply = mk1Var.apply(sApply, this);
                            if (this.terminate) {
                                this.cancelled = true;
                                this.state = null;
                                dispose(sApply);
                                return;
                            }
                            j2++;
                        } catch (Throwable th) {
                            u17.b(th);
                            this.cancelled = true;
                            this.state = null;
                            onError(th);
                            dispose(sApply);
                            return;
                        }
                    }
                }
            } while (j != 0);
        }
    }
}
