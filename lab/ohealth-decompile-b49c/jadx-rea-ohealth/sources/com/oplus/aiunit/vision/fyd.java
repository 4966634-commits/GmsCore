package com.oplus.aiunit.vision;

import java.util.concurrent.locks.LockSupport;

/* loaded from: classes4.dex */
public final class fyd {
    public static void a(Object obj, long j) {
        LockSupport.parkNanos(obj, Math.min(j, 2147483647999999999L));
    }
}
