package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.itl;

/* loaded from: classes12.dex */
final class FlowableRangeLong$RangeSubscription extends FlowableRangeLong$BaseRangeSubscription {
    private static final long serialVersionUID = 2587302975077663557L;
    final itl<? super Long> downstream;

    public FlowableRangeLong$RangeSubscription(itl<? super Long> itlVar, long j, long j2) {
        super(j, j2);
        this.downstream = itlVar;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
    public void fastPath() {
        long j = this.end;
        itl<? super Long> itlVar = this.downstream;
        for (long j2 = this.index; j2 != j; j2++) {
            if (this.cancelled) {
                return;
            }
            itlVar.onNext(Long.valueOf(j2));
        }
        if (this.cancelled) {
            return;
        }
        itlVar.onComplete();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
    
        r11.index = r2;
        r12 = addAndGet(-r7);
     */
    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void slowPath(long j) {
        long j2 = this.end;
        long j3 = this.index;
        itl<? super Long> itlVar = this.downstream;
        do {
            long j4 = 0;
            while (true) {
                if (j4 == j || j3 == j2) {
                    if (j3 == j2) {
                        if (this.cancelled) {
                            return;
                        }
                        itlVar.onComplete();
                        return;
                    } else {
                        j = get();
                        if (j4 == j) {
                            break;
                        }
                    }
                } else {
                    if (this.cancelled) {
                        return;
                    }
                    itlVar.onNext(Long.valueOf(j3));
                    j4++;
                    j3++;
                }
            }
        } while (j != 0);
    }
}
