package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.itl;

/* loaded from: classes12.dex */
final class FlowableFromArray$ArraySubscription<T> extends FlowableFromArray$BaseArraySubscription<T> {
    private static final long serialVersionUID = 2587302975077663557L;
    final itl<? super T> downstream;

    public FlowableFromArray$ArraySubscription(itl<? super T> itlVar, T[] tArr) {
        super(tArr);
        this.downstream = itlVar;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
    public void fastPath() {
        T[] tArr = this.array;
        int length = tArr.length;
        itl<? super T> itlVar = this.downstream;
        for (int i = this.index; i != length; i++) {
            if (this.cancelled) {
                return;
            }
            T t = tArr[i];
            if (t == null) {
                itlVar.onError(new NullPointerException("The element at index " + i + " is null"));
                return;
            }
            itlVar.onNext(t);
        }
        if (this.cancelled) {
            return;
        }
        itlVar.onComplete();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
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
        itl<? super T> itlVar = this.downstream;
        do {
            long j2 = 0;
            while (true) {
                if (j2 == j || i == length) {
                    if (i == length) {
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
                    T t = tArr[i];
                    if (t == null) {
                        itlVar.onError(new NullPointerException("The element at index " + i + " is null"));
                        return;
                    }
                    itlVar.onNext(t);
                    j2++;
                    i++;
                }
            }
        } while (j != 0);
    }
}
