package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import java.util.Objects;

/* loaded from: classes12.dex */
final class FlowableOnErrorNext$OnErrorNextSubscriber<T> extends SubscriptionArbiter implements v28<T> {
    private static final long serialVersionUID = 4063763155303814625L;
    boolean done;
    final itl<? super T> downstream;
    final g98<? super Throwable, ? extends j4f<? extends T>> nextSupplier;
    boolean once;
    long produced;

    public FlowableOnErrorNext$OnErrorNextSubscriber(itl<? super T> itlVar, g98<? super Throwable, ? extends j4f<? extends T>> g98Var) {
        super(false);
        this.downstream = itlVar;
        this.nextSupplier = g98Var;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        this.once = true;
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.once) {
            if (this.done) {
                gfh.u(th);
                return;
            } else {
                this.downstream.onError(th);
                return;
            }
        }
        this.once = true;
        try {
            j4f<? extends T> j4fVarApply = this.nextSupplier.apply(th);
            Objects.requireNonNull(j4fVarApply, "The nextSupplier returned a null Publisher");
            j4f<? extends T> j4fVar = j4fVarApply;
            long j = this.produced;
            if (j != 0) {
                produced(j);
            }
            j4fVar.subscribe(this);
        } catch (Throwable th2) {
            u17.b(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (this.done) {
            return;
        }
        if (!this.once) {
            this.produced++;
        }
        this.downstream.onNext(t);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        setSubscription(ktlVar);
    }
}
