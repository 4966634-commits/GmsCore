package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public final class yys {

    @Nullable
    public static yys a;

    public static synchronized yys a() {
        try {
            if (a == null) {
                a = new yys();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static void b() {
        wys.a();
    }
}
