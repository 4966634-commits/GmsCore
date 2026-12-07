package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
final class FlowableUsing$UsingSubscriber<T, D> extends AtomicBoolean implements v28<T>, ktl {
    private static final long serialVersionUID = 5904473792286235046L;
    final a04<? super D> disposer;
    final itl<? super T> downstream;
    final boolean eager;
    final D resource;
    ktl upstream;

    public FlowableUsing$UsingSubscriber(itl<? super T> itlVar, D d, a04<? super D> a04Var, boolean z) {
        this.downstream = itlVar;
        this.resource = d;
        this.disposer = a04Var;
        this.eager = z;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (this.eager) {
            disposeResource();
            this.upstream.cancel();
            this.upstream = SubscriptionHelper.CANCELLED;
        } else {
            this.upstream.cancel();
            this.upstream = SubscriptionHelper.CANCELLED;
            disposeResource();
        }
    }

    public void disposeResource() {
        if (compareAndSet(false, true)) {
            try {
                this.disposer.accept(this.resource);
            } catch (Throwable th) {
                u17.b(th);
                gfh.u(th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (!this.eager) {
            this.downstream.onComplete();
            disposeResource();
            return;
        }
        if (compareAndSet(false, true)) {
            try {
                this.disposer.accept(this.resource);
            } catch (Throwable th) {
                u17.b(th);
                this.downstream.onError(th);
                return;
            }
        }
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (!this.eager) {
            this.downstream.onError(th);
            disposeResource();
            return;
        }
        if (compareAndSet(false, true)) {
            try {
                this.disposer.accept(this.resource);
                th = null;
            } catch (Throwable th2) {
                th = th2;
                u17.b(th);
            }
        } else {
            th = null;
        }
        if (th != null) {
            this.downstream.onError(new CompositeException(th, th));
        } else {
            this.downstream.onError(th);
        }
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
