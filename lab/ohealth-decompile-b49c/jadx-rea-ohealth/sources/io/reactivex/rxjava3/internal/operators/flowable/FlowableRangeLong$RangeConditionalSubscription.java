package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.cr3;

/* loaded from: classes12.dex */
final class FlowableRangeLong$RangeConditionalSubscription extends FlowableRangeLong$BaseRangeSubscription {
    private static final long serialVersionUID = 2587302975077663557L;
    final cr3<? super Long> downstream;

    public FlowableRangeLong$RangeConditionalSubscription(cr3<? super Long> cr3Var, long j, long j2) {
        super(j, j2);
        this.downstream = cr3Var;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
    public void fastPath() {
        long j = this.end;
        cr3<? super Long> cr3Var = this.downstream;
        for (long j2 = this.index; j2 != j; j2++) {
            if (this.cancelled) {
                return;
            }
            cr3Var.tryOnNext(Long.valueOf(j2));
        }
        if (this.cancelled) {
            return;
        }
        cr3Var.onComplete();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0039, code lost:
    
        r12.index = r2;
        r13 = addAndGet(-r7);
     */
    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void slowPath(long j) {
        long j2 = this.end;
        long j3 = this.index;
        cr3<? super Long> cr3Var = this.downstream;
        do {
            long j4 = 0;
            while (true) {
                if (j4 == j || j3 == j2) {
                    if (j3 == j2) {
                        if (this.cancelled) {
                            return;
                        }
                        cr3Var.onComplete();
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
                    if (cr3Var.tryOnNext(Long.valueOf(j3))) {
                        j4++;
                    }
                    j3++;
                }
            }
        } while (j != 0);
    }
}
