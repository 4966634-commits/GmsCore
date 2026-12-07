package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.itl;

/* loaded from: classes12.dex */
final class FlowableRange$RangeSubscription extends FlowableRange$BaseRangeSubscription {
    private static final long serialVersionUID = 2587302975077663557L;
    final itl<? super Integer> downstream;

    public FlowableRange$RangeSubscription(itl<? super Integer> itlVar, int i, int i2) {
        super(i, i2);
        this.downstream = itlVar;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRange$BaseRangeSubscription
    public void fastPath() {
        int i = this.end;
        itl<? super Integer> itlVar = this.downstream;
        for (int i2 = this.index; i2 != i; i2++) {
            if (this.cancelled) {
                return;
            }
            itlVar.onNext(Integer.valueOf(i2));
        }
        if (this.cancelled) {
            return;
        }
        itlVar.onComplete();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        r9.index = r1;
        r10 = addAndGet(-r5);
     */
    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRange$BaseRangeSubscription
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void slowPath(long j) {
        int i = this.end;
        int i2 = this.index;
        itl<? super Integer> itlVar = this.downstream;
        do {
            long j2 = 0;
            while (true) {
                if (j2 == j || i2 == i) {
                    if (i2 == i) {
                        if (this.cancelled) {
                            return;
                        }
                        itlVar.onComplete();
                        return;
                    } else {
                        j = get();
                        if (j2 == j) {
                            break;
                        }
                    }
                } else {
                    if (this.cancelled) {
                        return;
                    }
                    itlVar.onNext(Integer.valueOf(i2));
                    j2++;
                    i2++;
                }
            }
        } while (j != 0);
    }
}
