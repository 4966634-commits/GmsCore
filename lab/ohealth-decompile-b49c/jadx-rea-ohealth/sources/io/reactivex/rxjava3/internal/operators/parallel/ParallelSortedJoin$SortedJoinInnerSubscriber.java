package io.reactivex.rxjava3.internal.operators.parallel;

import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class ParallelSortedJoin$SortedJoinInnerSubscriber<T> extends AtomicReference<ktl> implements v28<List<T>> {
    private static final long serialVersionUID = 6751017204873808094L;
    final int index;
    final ParallelSortedJoin$SortedJoinSubscription<T> parent;

    public ParallelSortedJoin$SortedJoinInnerSubscriber(ParallelSortedJoin$SortedJoinSubscription<T> parallelSortedJoin$SortedJoinSubscription, int i) {
        this.parent = parallelSortedJoin$SortedJoinSubscription;
        this.index = i;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.parent.innerError(th);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        SubscriptionHelper.setOnce(this, ktlVar, Long.MAX_VALUE);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(List<T> list) {
        this.parent.innerNext(list, this.index);
    }
}
