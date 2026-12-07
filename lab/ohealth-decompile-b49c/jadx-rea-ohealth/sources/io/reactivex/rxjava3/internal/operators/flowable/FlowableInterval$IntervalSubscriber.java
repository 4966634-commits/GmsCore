package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableInterval$IntervalSubscriber extends AtomicLong implements ktl, Runnable {
    private static final long serialVersionUID = -2809475196591179431L;
    long count;
    final itl<? super Long> downstream;
    final AtomicReference<io.reactivex.rxjava3.disposables.a> resource = new AtomicReference<>();

    public FlowableInterval$IntervalSubscriber(itl<? super Long> itlVar) {
        this.downstream = itlVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        DisposableHelper.dispose(this.resource);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b01.a(this, j);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.resource.get() != DisposableHelper.DISPOSED) {
            if (get() != 0) {
                itl<? super Long> itlVar = this.downstream;
                long j = this.count;
                this.count = j + 1;
                itlVar.onNext(Long.valueOf(j));
                b01.e(this, 1L);
                return;
            }
            this.downstream.onError(new MissingBackpressureException("Can't deliver value " + this.count + " due to lack of requests"));
            DisposableHelper.dispose(this.resource);
        }
    }

    public void setResource(io.reactivex.rxjava3.disposables.a aVar) {
        DisposableHelper.setOnce(this.resource, aVar);
    }
}
