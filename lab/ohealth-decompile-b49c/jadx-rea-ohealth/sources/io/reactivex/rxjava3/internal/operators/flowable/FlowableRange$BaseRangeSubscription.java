package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;

/* loaded from: classes12.dex */
abstract class FlowableRange$BaseRangeSubscription extends BasicQueueSubscription<Integer> {
    private static final long serialVersionUID = -2252972430506210021L;
    volatile boolean cancelled;
    final int end;
    int index;

    public FlowableRange$BaseRangeSubscription(int i, int i2) {
        this.index = i;
        this.end = i2;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, com.oplus.aiunit.vision.ktl
    public final void cancel() {
        this.cancelled = true;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, com.oplus.aiunit.vision.sji
    public final void clear() {
        this.index = this.end;
    }

    public abstract void fastPath();

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, com.oplus.aiunit.vision.sji
    public final boolean isEmpty() {
        return this.index == this.end;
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

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, com.oplus.aiunit.vision.sji
    public final Integer poll() {
        int i = this.index;
        if (i == this.end) {
            return null;
        }
        this.index = i + 1;
        return Integer.valueOf(i);
    }
}
