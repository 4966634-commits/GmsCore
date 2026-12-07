package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LruCache;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes9.dex */
public class y3b {
    public static final y3b b = new y3b();
    public final LruCache<String, x3b> a = new LruCache<>(20);

    @VisibleForTesting
    public y3b() {
    }

    public static y3b c() {
        return b;
    }

    public void a() {
        this.a.evictAll();
    }

    @Nullable
    public x3b b(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return this.a.get(str);
    }

    public void d(@Nullable String str, x3b x3bVar) {
        if (str == null) {
            return;
        }
        this.a.put(str, x3bVar);
    }
}
