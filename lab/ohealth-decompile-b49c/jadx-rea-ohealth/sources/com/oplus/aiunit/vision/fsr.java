package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import java.util.List;

/* loaded from: classes3.dex */
public final class fsr {
    public static <T> int a(@Nullable T t, List<T> list) {
        if (t == null) {
            return -1;
        }
        int iIndexOf = list.indexOf(t);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        list.add(t);
        return list.size() - 1;
    }
}
