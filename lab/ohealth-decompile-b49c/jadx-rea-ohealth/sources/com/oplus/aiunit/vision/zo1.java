package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class zo1 {
    public static void a() {
        if (gfh.k()) {
            if ((Thread.currentThread() instanceof qvc) || gfh.s()) {
                throw new IllegalStateException("Attempt to block on a Scheduler " + Thread.currentThread().getName() + " that doesn't support blocking operators as they may lead to deadlock");
            }
        }
    }
}
