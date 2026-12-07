package autodispose2;

import com.oplus.aiunit.vision.bw0;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.wv0;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
enum AutoSubscriptionHelper implements ktl {
    CANCELLED;

    public static void deferredRequest(AtomicReference<ktl> atomicReference, AtomicLong atomicLong, long j) {
        ktl ktlVar = atomicReference.get();
        if (ktlVar != null) {
            ktlVar.request(j);
            return;
        }
        if (validate(j)) {
            wv0.a(atomicLong, j);
            ktl ktlVar2 = atomicReference.get();
            if (ktlVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    ktlVar2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<ktl> atomicReference, AtomicLong atomicLong, ktl ktlVar) {
        if (!setOnce(atomicReference, ktlVar)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        ktlVar.request(andSet);
        return true;
    }

    public static boolean isCancelled(ktl ktlVar) {
        return ktlVar == CANCELLED;
    }

    public static boolean replace(AtomicReference<ktl> atomicReference, ktl ktlVar) {
        ktl ktlVar2;
        do {
            ktlVar2 = atomicReference.get();
            if (ktlVar2 == CANCELLED) {
                if (ktlVar == null) {
                    return false;
                }
                ktlVar.cancel();
                return false;
            }
        } while (!qxe.a(atomicReference, ktlVar2, ktlVar));
        return true;
    }

    public static void reportMoreProduced(long j) {
        gfh.u(new IllegalStateException("More produced than requested: " + j));
    }

    public static void reportSubscriptionSet() {
        gfh.u(new IllegalStateException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<ktl> atomicReference, ktl ktlVar) {
        ktl ktlVar2;
        do {
            ktlVar2 = atomicReference.get();
            if (ktlVar2 == CANCELLED) {
                if (ktlVar == null) {
                    return false;
                }
                ktlVar.cancel();
                return false;
            }
        } while (!qxe.a(atomicReference, ktlVar2, ktlVar));
        if (ktlVar2 == null) {
            return true;
        }
        ktlVar2.cancel();
        return true;
    }

    public static boolean setIfNotSet(AtomicReference<ktl> atomicReference, ktl ktlVar) {
        bw0.a(ktlVar, "s is null");
        return qxe.a(atomicReference, null, ktlVar);
    }

    public static boolean setOnce(AtomicReference<ktl> atomicReference, ktl ktlVar) {
        bw0.a(ktlVar, "s is null");
        if (qxe.a(atomicReference, null, ktlVar)) {
            return true;
        }
        ktlVar.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        reportSubscriptionSet();
        return false;
    }

    public static boolean validate(ktl ktlVar, ktl ktlVar2) {
        if (ktlVar2 == null) {
            gfh.u(new NullPointerException("next is null"));
            return false;
        }
        if (ktlVar == null) {
            return true;
        }
        ktlVar2.cancel();
        reportSubscriptionSet();
        return false;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
    }

    public static boolean cancel(AtomicReference<ktl> atomicReference) {
        ktl andSet;
        ktl ktlVar = atomicReference.get();
        AutoSubscriptionHelper autoSubscriptionHelper = CANCELLED;
        if (ktlVar == autoSubscriptionHelper || (andSet = atomicReference.getAndSet(autoSubscriptionHelper)) == autoSubscriptionHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        gfh.u(new IllegalArgumentException("n > 0 required but it was " + j));
        return false;
    }
}
