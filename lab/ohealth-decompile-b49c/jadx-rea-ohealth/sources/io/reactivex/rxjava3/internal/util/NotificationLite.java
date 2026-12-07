package io.reactivex.rxjava3.internal.util;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import io.reactivex.rxjava3.disposables.a;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes12.dex */
public enum NotificationLite {
    COMPLETE;

    public static final class DisposableNotification implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
        final a upstream;

        public DisposableNotification(a aVar) {
            this.upstream = aVar;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.upstream + "]";
        }
    }

    public static final class ErrorNotification implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;
        final Throwable e;

        public ErrorNotification(Throwable th) {
            this.e = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ErrorNotification) {
                return Objects.equals(this.e, ((ErrorNotification) obj).e);
            }
            return false;
        }

        public int hashCode() {
            return this.e.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.e + "]";
        }
    }

    public static final class SubscriptionNotification implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
        final ktl upstream;

        public SubscriptionNotification(ktl ktlVar) {
            this.upstream = ktlVar;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.upstream + "]";
        }
    }

    public static <T> boolean accept(Object obj, itl<? super T> itlVar) {
        if (obj == COMPLETE) {
            itlVar.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            itlVar.onError(((ErrorNotification) obj).e);
            return true;
        }
        itlVar.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, itl<? super T> itlVar) {
        if (obj == COMPLETE) {
            itlVar.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            itlVar.onError(((ErrorNotification) obj).e);
            return true;
        }
        if (obj instanceof SubscriptionNotification) {
            itlVar.onSubscribe(((SubscriptionNotification) obj).upstream);
            return false;
        }
        itlVar.onNext(obj);
        return false;
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(a aVar) {
        return new DisposableNotification(aVar);
    }

    public static Object error(Throwable th) {
        return new ErrorNotification(th);
    }

    public static a getDisposable(Object obj) {
        return ((DisposableNotification) obj).upstream;
    }

    public static Throwable getError(Object obj) {
        return ((ErrorNotification) obj).e;
    }

    public static ktl getSubscription(Object obj) {
        return ((SubscriptionNotification) obj).upstream;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof DisposableNotification;
    }

    public static boolean isError(Object obj) {
        return obj instanceof ErrorNotification;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof SubscriptionNotification;
    }

    public static <T> Object next(T t) {
        return t;
    }

    public static Object subscription(ktl ktlVar) {
        return new SubscriptionNotification(ktlVar);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object obj, bed<? super T> bedVar) {
        if (obj == COMPLETE) {
            bedVar.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            bedVar.onError(((ErrorNotification) obj).e);
            return true;
        }
        bedVar.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, bed<? super T> bedVar) {
        if (obj == COMPLETE) {
            bedVar.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            bedVar.onError(((ErrorNotification) obj).e);
            return true;
        }
        if (obj instanceof DisposableNotification) {
            bedVar.onSubscribe(((DisposableNotification) obj).upstream);
            return false;
        }
        bedVar.onNext(obj);
        return false;
    }
}
