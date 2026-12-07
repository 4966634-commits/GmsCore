package com.google.common.collect;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public final class o {
    public static <T> T[] a(Object[] objArr, int i, int i2, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i, i2, tArr.getClass());
    }

    public static <E extends Enum<E>> Class<E> b(E e) {
        return e.getDeclaringClass();
    }

    public static <T> T[] c(T[] tArr, int i) {
        if (tArr.length != 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 0);
        }
        return (T[]) Arrays.copyOf(tArr, i);
    }

    public static <K, V> Map<K, V> d(int i) {
        return CompactHashMap.createWithExpectedSize(i);
    }

    public static <E> Set<E> e(int i) {
        return CompactHashSet.createWithExpectedSize(i);
    }

    public static <K, V> Map<K, V> f(int i) {
        return CompactLinkedHashMap.createWithExpectedSize(i);
    }

    public static <E> Set<E> g(int i) {
        return CompactLinkedHashSet.createWithExpectedSize(i);
    }

    public static <K, V> Map<K, V> h() {
        return CompactHashMap.create();
    }

    public static <K, V> Map<K, V> i(int i) {
        return Maps.t(i);
    }

    public static MapMaker j(MapMaker mapMaker) {
        return mapMaker.l();
    }
}
