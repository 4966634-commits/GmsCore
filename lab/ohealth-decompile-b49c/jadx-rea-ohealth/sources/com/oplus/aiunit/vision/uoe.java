package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class uoe {
    public static void a(Throwable th) {
        jse.s(th);
        if (th instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}
