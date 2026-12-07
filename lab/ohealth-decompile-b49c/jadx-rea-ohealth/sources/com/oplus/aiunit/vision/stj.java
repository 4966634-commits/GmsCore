package com.oplus.aiunit.vision;

import com.google.common.collect.Ordering;
import java.util.Comparator;
import java.util.SortedSet;

/* loaded from: classes4.dex */
public final class stj {
    public static <E> Comparator<? super E> a(SortedSet<E> sortedSet) {
        Comparator<? super E> comparator = sortedSet.comparator();
        return comparator == null ? Ordering.natural() : comparator;
    }

    public static boolean b(Comparator<?> comparator, Iterable<?> iterable) {
        Comparator comparator2;
        jse.s(comparator);
        jse.s(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = a((SortedSet) iterable);
        } else {
            if (!(iterable instanceof rtj)) {
                return false;
            }
            comparator2 = ((rtj) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }
}
