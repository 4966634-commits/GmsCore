package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public final class u5t {

    @Nullable
    public static u5t a;

    public static synchronized u5t a() {
        try {
            if (a == null) {
                a = new u5t();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
