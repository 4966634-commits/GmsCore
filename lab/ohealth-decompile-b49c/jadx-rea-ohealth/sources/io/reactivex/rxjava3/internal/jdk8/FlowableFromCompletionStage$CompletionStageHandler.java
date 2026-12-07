package io.reactivex.rxjava3.internal.jdk8;

import com.oplus.aiunit.vision.itl;
import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import java.util.function.BiConsumer;

/* loaded from: classes12.dex */
final class FlowableFromCompletionStage$CompletionStageHandler<T> extends DeferredScalarSubscription<T> implements BiConsumer<T, Throwable> {
    private static final long serialVersionUID = 4665335664328839859L;
    final FlowableFromCompletionStage$BiConsumerAtomicReference<T> whenReference;

    public FlowableFromCompletionStage$CompletionStageHandler(itl<? super T> itlVar, FlowableFromCompletionStage$BiConsumerAtomicReference<T> flowableFromCompletionStage$BiConsumerAtomicReference) {
        super(itlVar);
        this.whenReference = flowableFromCompletionStage$BiConsumerAtomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.function.BiConsumer
    public /* bridge */ /* synthetic */ void accept(Object obj, Throwable th) {
        accept2((FlowableFromCompletionStage$CompletionStageHandler<T>) obj, th);
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription, io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
    public void cancel() {
        super.cancel();
        this.whenReference.set(null);
    }

    /* renamed from: accept, reason: avoid collision after fix types in other method */
    public void accept2(T t, Throwable th) {
        if (th != null) {
            this.downstream.onError(th);
        } else if (t != null) {
            complete(t);
        } else {
            this.downstream.onError(new NullPointerException("The CompletionStage terminated with null."));
        }
    }
}
