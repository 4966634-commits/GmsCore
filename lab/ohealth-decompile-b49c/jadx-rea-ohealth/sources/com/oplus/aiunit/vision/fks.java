package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public final class fks {

    @Nullable
    public static fks a;

    public static synchronized fks a() {
        try {
            if (a == null) {
                a = new fks();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static final boolean b() {
        return bks.a("mlkit-dev-profiling");
    }
}
