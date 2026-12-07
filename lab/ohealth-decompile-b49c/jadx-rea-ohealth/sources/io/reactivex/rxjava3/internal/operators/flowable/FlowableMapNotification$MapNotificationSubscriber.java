package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gxl;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.Objects;

/* loaded from: classes12.dex */
final class FlowableMapNotification$MapNotificationSubscriber<T, R> extends SinglePostCompleteSubscriber<T, R> {
    private static final long serialVersionUID = 2757120512858778108L;
    final gxl<? extends R> onCompleteSupplier;
    final g98<? super Throwable, ? extends R> onErrorMapper;
    final g98<? super T, ? extends R> onNextMapper;

    public FlowableMapNotification$MapNotificationSubscriber(itl<? super R> itlVar, g98<? super T, ? extends R> g98Var, g98<? super Throwable, ? extends R> g98Var2, gxl<? extends R> gxlVar) {
        super(itlVar);
        this.onNextMapper = g98Var;
        this.onErrorMapper = g98Var2;
        this.onCompleteSupplier = gxlVar;
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, com.oplus.aiunit.vision.itl
    public void onComplete() {
        try {
            R r = this.onCompleteSupplier.get();
            Objects.requireNonNull(r, "The onComplete publisher returned is null");
            complete(r);
        } catch (Throwable th) {
            u17.b(th);
            this.downstream.onError(th);
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        try {
            R rApply = this.onErrorMapper.apply(th);
            Objects.requireNonNull(rApply, "The onError publisher returned is null");
            complete(rApply);
        } catch (Throwable th2) {
            u17.b(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        try {
            R rApply = this.onNextMapper.apply(t);
            Objects.requireNonNull(rApply, "The onNext publisher returned is null");
            this.produced++;
            this.downstream.onNext(rApply);
        } catch (Throwable th) {
            u17.b(th);
            this.downstream.onError(th);
        }
    }
}
