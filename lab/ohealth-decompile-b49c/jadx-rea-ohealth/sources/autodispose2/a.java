package autodispose2;

import com.oplus.aiunit.vision.bw0;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qxe;
import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class a {
    public static String a(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }

    public static void b(Class<?> cls) {
        gfh.u(new ProtocolViolationException(a(cls.getName())));
    }

    public static boolean c(AtomicReference<ktl> atomicReference, ktl ktlVar, Class<?> cls) {
        bw0.a(ktlVar, "next is null");
        if (qxe.a(atomicReference, null, ktlVar)) {
            return true;
        }
        ktlVar.cancel();
        if (atomicReference.get() == AutoSubscriptionHelper.CANCELLED) {
            return false;
        }
        b(cls);
        return false;
    }

    public static boolean d(AtomicReference<io.reactivex.rxjava3.disposables.a> atomicReference, io.reactivex.rxjava3.disposables.a aVar, Class<?> cls) {
        bw0.a(aVar, "next is null");
        if (qxe.a(atomicReference, null, aVar)) {
            return true;
        }
        aVar.dispose();
        if (atomicReference.get() == AutoDisposableHelper.DISPOSED) {
            return false;
        }
        b(cls);
        return false;
    }
}
