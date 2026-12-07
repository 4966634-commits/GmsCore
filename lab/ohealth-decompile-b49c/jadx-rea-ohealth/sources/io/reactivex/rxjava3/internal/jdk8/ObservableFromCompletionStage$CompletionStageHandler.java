package io.reactivex.rxjava3.internal.jdk8;

import com.oplus.aiunit.vision.bed;
import io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;
import java.util.function.BiConsumer;

/* loaded from: classes12.dex */
final class ObservableFromCompletionStage$CompletionStageHandler<T> extends DeferredScalarDisposable<T> implements BiConsumer<T, Throwable> {
    private static final long serialVersionUID = 4665335664328839859L;
    final ObservableFromCompletionStage$BiConsumerAtomicReference<T> whenReference;

    public ObservableFromCompletionStage$CompletionStageHandler(bed<? super T> bedVar, ObservableFromCompletionStage$BiConsumerAtomicReference<T> observableFromCompletionStage$BiConsumerAtomicReference) {
        super(bedVar);
        this.whenReference = observableFromCompletionStage$BiConsumerAtomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.function.BiConsumer
    public /* bridge */ /* synthetic */ void accept(Object obj, Throwable th) {
        accept2((ObservableFromCompletionStage$CompletionStageHandler<T>) obj, th);
    }

    @Override // io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable, io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.a
    public void dispose() {
        super.dispose();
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
