package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.cr3;

/* loaded from: classes12.dex */
final class FlowableRange$RangeConditionalSubscription extends FlowableRange$BaseRangeSubscription {
    private static final long serialVersionUID = 2587302975077663557L;
    final cr3<? super Integer> downstream;

    public FlowableRange$RangeConditionalSubscription(cr3<? super Integer> cr3Var, int i, int i2) {
        super(i, i2);
        this.downstream = cr3Var;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRange$BaseRangeSubscription
    public void fastPath() {
        int i = this.end;
        cr3<? super Integer> cr3Var = this.downstream;
        for (int i2 = this.index; i2 != i; i2++) {
            if (this.cancelled) {
                return;
            }
            cr3Var.tryOnNext(Integer.valueOf(i2));
        }
        if (this.cancelled) {
            return;
        }
        cr3Var.onComplete();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0036, code lost:
    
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
        cr3<? super Integer> cr3Var = this.downstream;
        do {
            long j2 = 0;
            while (true) {
                if (j2 == j || i2 == i) {
                    if (i2 == i) {
                        if (this.cancelled) {
                            return;
                        }
                        cr3Var.onComplete();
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
                    if (cr3Var.tryOnNext(Integer.valueOf(i2))) {
                        j2++;
                    }
                    i2++;
                }
            }
        } while (j != 0);
    }
}
