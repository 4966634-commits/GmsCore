package io.reactivex.rxjava3.internal.operators.parallel;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class ParallelSortedJoin$SortedJoinSubscription<T> extends AtomicInteger implements ktl {
    private static final long serialVersionUID = 3481980673745556697L;
    volatile boolean cancelled;
    final Comparator<? super T> comparator;
    final itl<? super T> downstream;
    final int[] indexes;
    final List<T>[] lists;
    final ParallelSortedJoin$SortedJoinInnerSubscriber<T>[] subscribers;
    final AtomicLong requested = new AtomicLong();
    final AtomicInteger remaining = new AtomicInteger();
    final AtomicReference<Throwable> error = new AtomicReference<>();

    public ParallelSortedJoin$SortedJoinSubscription(itl<? super T> itlVar, int i, Comparator<? super T> comparator) {
        this.downstream = itlVar;
        this.comparator = comparator;
        ParallelSortedJoin$SortedJoinInnerSubscriber<T>[] parallelSortedJoin$SortedJoinInnerSubscriberArr = new ParallelSortedJoin$SortedJoinInnerSubscriber[i];
        for (int i2 = 0; i2 < i; i2++) {
            parallelSortedJoin$SortedJoinInnerSubscriberArr[i2] = new ParallelSortedJoin$SortedJoinInnerSubscriber<>(this, i2);
        }
        this.subscribers = parallelSortedJoin$SortedJoinInnerSubscriberArr;
        this.lists = new List[i];
        this.indexes = new int[i];
        this.remaining.lazySet(i);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        cancelAll();
        if (getAndIncrement() == 0) {
            Arrays.fill(this.lists, (Object) null);
        }
    }

    public void cancelAll() {
        for (ParallelSortedJoin$SortedJoinInnerSubscriber<T> parallelSortedJoin$SortedJoinInnerSubscriber : this.subscribers) {
            parallelSortedJoin$SortedJoinInnerSubscriber.cancel();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00aa, code lost:
    
        if (r19.cancelled == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ac, code lost:
    
        java.util.Arrays.fill(r3, (java.lang.Object) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b0, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b1, code lost:
    
        r5 = r19.error.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ba, code lost:
    
        if (r5 == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bc, code lost:
    
        cancelAll();
        java.util.Arrays.fill(r3, (java.lang.Object) null);
        r2.onError(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c6, code lost:
    
        if (r14 >= r4) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d0, code lost:
    
        if (r0[r14] == r3[r14].size()) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d4, code lost:
    
        if (r11 == 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d6, code lost:
    
        com.oplus.aiunit.vision.b01.e(r19.requested, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00db, code lost:
    
        r6 = addAndGet(-r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e3, code lost:
    
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e6, code lost:
    
        java.util.Arrays.fill(r3, (java.lang.Object) null);
        r2.onComplete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ed, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        itl<? super T> itlVar = this.downstream;
        List<T>[] listArr = this.lists;
        int[] iArr = this.indexes;
        int length = iArr.length;
        int iAddAndGet = 1;
        do {
            long j = this.requested.get();
            long j2 = 0;
            while (true) {
                int i = 0;
                if (j2 == j) {
                    break;
                }
                if (this.cancelled) {
                    Arrays.fill(listArr, (Object) null);
                    return;
                }
                Throwable th = this.error.get();
                if (th != null) {
                    cancelAll();
                    Arrays.fill(listArr, (Object) null);
                    itlVar.onError(th);
                    return;
                }
                int i2 = -1;
                T t = null;
                while (i < length) {
                    List<T> list = listArr[i];
                    int i3 = iArr[i];
                    if (list.size() != i3) {
                        if (t == null) {
                            t = list.get(i3);
                        } else {
                            T t2 = list.get(i3);
                            try {
                                if (this.comparator.compare(t, t2) > 0) {
                                    t = t2;
                                }
                            } catch (Throwable th2) {
                                u17.b(th2);
                                cancelAll();
                                Arrays.fill(listArr, (Object) null);
                                if (!qxe.a(this.error, null, th2)) {
                                    gfh.u(th2);
                                }
                                itlVar.onError(this.error.get());
                                return;
                            }
                        }
                        i2 = i;
                    }
                    i++;
                }
                if (t == null) {
                    Arrays.fill(listArr, (Object) null);
                    itlVar.onComplete();
                    return;
                } else {
                    itlVar.onNext(t);
                    iArr[i2] = iArr[i2] + 1;
                    j2++;
                }
            }
        } while (iAddAndGet != 0);
    }

    public void innerError(Throwable th) {
        if (qxe.a(this.error, null, th)) {
            drain();
        } else if (th != this.error.get()) {
            gfh.u(th);
        }
    }

    public void innerNext(List<T> list, int i) {
        this.lists[i] = list;
        if (this.remaining.decrementAndGet() == 0) {
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b01.a(this.requested, j);
            if (this.remaining.get() == 0) {
                drain();
            }
        }
    }
}
