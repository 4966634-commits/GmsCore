package com.oplus.aiunit.vision;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public final class tkr {

    @Nullable
    @GuardedBy("GservicesDelegateSupplier.class")
    public static skr a;

    public static synchronized skr a() {
        try {
            if (a == null) {
                b(new lmr());
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static synchronized void b(skr skrVar) {
        if (a != null) {
            throw new IllegalStateException("init() already called");
        }
        a = skrVar;
    }
}
