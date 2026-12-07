package io.reactivex.rxjava3.internal.subscriptions;

import com.oplus.aiunit.vision.ktl;
import io.reactivex.rxjava3.disposables.a;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes12.dex */
public final class ArrayCompositeSubscription extends AtomicReferenceArray<ktl> implements a {
    private static final long serialVersionUID = 2746389416410565408L;

    public ArrayCompositeSubscription(int i) {
        super(i);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        ktl andSet;
        if (get(0) != SubscriptionHelper.CANCELLED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                ktl ktlVar = get(i);
                SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
                if (ktlVar != subscriptionHelper && (andSet = getAndSet(i, subscriptionHelper)) != subscriptionHelper && andSet != null) {
                    andSet.cancel();
                }
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return get(0) == SubscriptionHelper.CANCELLED;
    }

    public ktl replaceResource(int i, ktl ktlVar) {
        ktl ktlVar2;
        do {
            ktlVar2 = get(i);
            if (ktlVar2 == SubscriptionHelper.CANCELLED) {
                if (ktlVar == null) {
                    return null;
                }
                ktlVar.cancel();
                return null;
            }
        } while (!compareAndSet(i, ktlVar2, ktlVar));
        return ktlVar2;
    }

    public boolean setResource(int i, ktl ktlVar) {
        ktl ktlVar2;
        do {
            ktlVar2 = get(i);
            if (ktlVar2 == SubscriptionHelper.CANCELLED) {
                if (ktlVar == null) {
                    return false;
                }
                ktlVar.cancel();
                return false;
            }
        } while (!compareAndSet(i, ktlVar2, ktlVar));
        if (ktlVar2 == null) {
            return true;
        }
        ktlVar2.cancel();
        return true;
    }
}
