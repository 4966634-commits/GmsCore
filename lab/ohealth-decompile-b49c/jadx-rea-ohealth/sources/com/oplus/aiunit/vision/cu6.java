package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LruCache;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes7.dex */
public class cu6 {
    public static final cu6 b = new cu6();
    public final LruCache<String, et6> a = new LruCache<>(20);

    @VisibleForTesting
    public cu6() {
    }

    public static cu6 b() {
        return b;
    }

    @Nullable
    public et6 a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return this.a.get(str);
    }

    public void c(@Nullable String str, et6 et6Var) {
        if (str == null) {
            return;
        }
        this.a.put(str, et6Var);
    }
}
