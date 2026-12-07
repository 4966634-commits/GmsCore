package io.reactivex.rxjava3.processors;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.r28;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class PublishProcessor<T> extends r28<T> {
    public static final PublishSubscription[] l = new PublishSubscription[0];
    public static final PublishSubscription[] m = new PublishSubscription[0];
    public final AtomicReference<PublishSubscription<T>[]> j = new AtomicReference<>(m);
    public Throwable k;

    public static final class PublishSubscription<T> extends AtomicLong implements ktl {
        private static final long serialVersionUID = 3562861878281475070L;
        final itl<? super T> downstream;
        final PublishProcessor<T> parent;

        public PublishSubscription(itl<? super T> itlVar, PublishProcessor<T> publishProcessor) {
            this.downstream = itlVar;
            this.parent = publishProcessor;
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.E(this);
            }
        }

        public boolean isCancelled() {
            return get() == Long.MIN_VALUE;
        }

        public boolean isFull() {
            return get() == 0;
        }

        public void onComplete() {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onError(th);
            } else {
                gfh.u(th);
            }
        }

        public void onNext(T t) {
            long j = get();
            if (j == Long.MIN_VALUE) {
                return;
            }
            if (j != 0) {
                this.downstream.onNext(t);
                b01.f(this, 1L);
            } else {
                cancel();
                this.downstream.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
            }
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                b01.b(this, j);
            }
        }
    }

    public static <T> PublishProcessor<T> D() {
        return new PublishProcessor<>();
    }

    public boolean C(PublishSubscription<T> publishSubscription) {
        PublishSubscription<T>[] publishSubscriptionArr;
        PublishSubscription[] publishSubscriptionArr2;
        do {
            publishSubscriptionArr = this.j.get();
            if (publishSubscriptionArr == l) {
                return false;
            }
            int length = publishSubscriptionArr.length;
            publishSubscriptionArr2 = new PublishSubscription[length + 1];
            System.arraycopy(publishSubscriptionArr, 0, publishSubscriptionArr2, 0, length);
            publishSubscriptionArr2[length] = publishSubscription;
        } while (!qxe.a(this.j, publishSubscriptionArr, publishSubscriptionArr2));
        return true;
    }

    public void E(PublishSubscription<T> publishSubscription) {
        PublishSubscription<T>[] publishSubscriptionArr;
        PublishSubscription[] publishSubscriptionArr2;
        do {
            publishSubscriptionArr = this.j.get();
            if (publishSubscriptionArr == l || publishSubscriptionArr == m) {
                return;
            }
            int length = publishSubscriptionArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (publishSubscriptionArr[i] == publishSubscription) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                publishSubscriptionArr2 = m;
            } else {
                PublishSubscription[] publishSubscriptionArr3 = new PublishSubscription[length - 1];
                System.arraycopy(publishSubscriptionArr, 0, publishSubscriptionArr3, 0, i);
                System.arraycopy(publishSubscriptionArr, i + 1, publishSubscriptionArr3, i, (length - i) - 1);
                publishSubscriptionArr2 = publishSubscriptionArr3;
            }
        } while (!qxe.a(this.j, publishSubscriptionArr, publishSubscriptionArr2));
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        PublishSubscription<T>[] publishSubscriptionArr = this.j.get();
        PublishSubscription<T>[] publishSubscriptionArr2 = l;
        if (publishSubscriptionArr == publishSubscriptionArr2) {
            return;
        }
        PublishSubscription<T>[] andSet = this.j.getAndSet(publishSubscriptionArr2);
        for (PublishSubscription<T> publishSubscription : andSet) {
            publishSubscription.onComplete();
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        ExceptionHelper.c(th, "onError called with a null Throwable.");
        PublishSubscription<T>[] publishSubscriptionArr = this.j.get();
        PublishSubscription<T>[] publishSubscriptionArr2 = l;
        if (publishSubscriptionArr == publishSubscriptionArr2) {
            gfh.u(th);
            return;
        }
        this.k = th;
        PublishSubscription<T>[] andSet = this.j.getAndSet(publishSubscriptionArr2);
        for (PublishSubscription<T> publishSubscription : andSet) {
            publishSubscription.onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        ExceptionHelper.c(t, "onNext called with a null value.");
        for (PublishSubscription<T> publishSubscription : this.j.get()) {
            publishSubscription.onNext(t);
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (this.j.get() == l) {
            ktlVar.cancel();
        } else {
            ktlVar.request(Long.MAX_VALUE);
        }
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        PublishSubscription<T> publishSubscription = new PublishSubscription<>(itlVar, this);
        itlVar.onSubscribe(publishSubscription);
        if (C(publishSubscription)) {
            if (publishSubscription.isCancelled()) {
                E(publishSubscription);
            }
        } else {
            Throwable th = this.k;
            if (th != null) {
                itlVar.onError(th);
            } else {
                itlVar.onComplete();
            }
        }
    }
}
