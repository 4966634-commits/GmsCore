package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.cr3;

/* loaded from: classes12.dex */
final class FlowableFromArray$ArrayConditionalSubscription<T> extends FlowableFromArray$BaseArraySubscription<T> {
    private static final long serialVersionUID = 2587302975077663557L;
    final cr3<? super T> downstream;

    public FlowableFromArray$ArrayConditionalSubscription(cr3<? super T> cr3Var, T[] tArr) {
        super(tArr);
        this.downstream = cr3Var;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
    public void fastPath() {
        T[] tArr = this.array;
        int length = tArr.length;
        cr3<? super T> cr3Var = this.downstream;
        for (int i = this.index; i != length; i++) {
            if (this.cancelled) {
                return;
            }
            T t = tArr[i];
            if (t == null) {
                cr3Var.onError(new NullPointerException("The element at index " + i + " is null"));
                return;
            }
            cr3Var.tryOnNext(t);
        }
        if (this.cancelled) {
            return;
        }
        cr3Var.onComplete();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        r10.index = r2;
        r11 = addAndGet(-r6);
     */
    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void slowPath(long j) {
        T[] tArr = this.array;
        int length = tArr.length;
        int i = this.index;
        cr3<? super T> cr3Var = this.downstream;
        do {
            long j2 = 0;
            while (true) {
                if (j2 == j || i == length) {
                    if (i == length) {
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
                    T t = tArr[i];
                    if (t == null) {
                        cr3Var.onError(new NullPointerException("The element at index " + i + " is null"));
                        return;
                    }
                    if (cr3Var.tryOnNext(t)) {
                        j2++;
                    }
                    i++;
                }
            }
        } while (j != 0);
    }
}
