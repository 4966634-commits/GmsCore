package com.oplus.aiunit.vision;

import autodispose2.OutsideScopeException;
import autodispose2.lifecycle.LifecycleEndedException;
import autodispose2.lifecycle.LifecycleNotStartedException;
import java.util.Comparator;

/* loaded from: classes9.dex */
public final class eua {
    public static final Comparator<Comparable<Object>> a = new Comparator() { // from class: com.oplus.aiunit.vision.dua
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo((Comparable) obj2);
        }
    };

    public static /* synthetic */ boolean b(Comparator comparator, Object obj, Object obj2) {
        return comparator.compare(obj2, obj) >= 0;
    }

    public static <E> dl3 c(aua<E> auaVar) throws OutsideScopeException {
        return d(auaVar, true);
    }

    public static <E> dl3 d(aua<E> auaVar, boolean z) throws Exception {
        E eB = auaVar.b();
        l84<E> l84VarD = auaVar.d();
        if (eB == null) {
            throw new LifecycleNotStartedException();
        }
        try {
            return e(auaVar.a(), l84VarD.apply(eB));
        } catch (Exception e) {
            if (!z || !(e instanceof LifecycleEndedException)) {
                return sk3.e(e);
            }
            a04<? super OutsideScopeException> a04VarA = zv0.a();
            if (a04VarA == null) {
                throw e;
            }
            try {
                a04VarA.accept((LifecycleEndedException) e);
                return sk3.b();
            } catch (Throwable th) {
                return sk3.e(th);
            }
        }
    }

    public static <E> dl3 e(ocd<E> ocdVar, E e) {
        return f(ocdVar, e, e instanceof Comparable ? a : null);
    }

    public static <E> dl3 f(ocd<E> ocdVar, final E e, final Comparator<E> comparator) {
        return ocdVar.z0(1L).F0(comparator != null ? new vse() { // from class: com.oplus.aiunit.vision.bua
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return eua.b(comparator, e, obj);
            }
        } : new vse() { // from class: com.oplus.aiunit.vision.cua
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return obj.equals(e);
            }
        }).Y();
    }
}
