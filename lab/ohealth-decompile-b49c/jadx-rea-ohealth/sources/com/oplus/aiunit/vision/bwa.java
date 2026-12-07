package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes8.dex */
public interface bwa {
    static <E> boolean a(List<E> list) {
        return list == null || list.isEmpty();
    }

    static <E> boolean b(List<E> list, int i) {
        return list != null && list.size() >= i;
    }
}
