package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes8.dex */
public final class i1f {
    public static final Object a = new Object();

    @Nullable
    public static volatile h1f b;

    @NonNull
    public static h1f a() {
        h1f y3eVar;
        h1f h1fVar = b;
        if (h1fVar != null) {
            return h1fVar;
        }
        synchronized (a) {
            try {
                y3eVar = b;
                if (y3eVar == null) {
                    y3eVar = new y3e();
                    b = y3eVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y3eVar;
    }

    public static void b() {
        if (b == null) {
            synchronized (a) {
                try {
                    if (b == null) {
                        b = new y3e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static boolean c() {
        return a().a();
    }
}
