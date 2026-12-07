package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public final class t5t {

    @Nullable
    public static c5t a;

    public static synchronized s4t a(k4t k4tVar) {
        try {
            if (a == null) {
                a = new c5t(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (s4t) a.b(k4tVar);
    }

    public static synchronized s4t b(String str) {
        return a(k4t.d(str).c());
    }
}
