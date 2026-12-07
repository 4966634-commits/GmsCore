package com.oplus.aiunit.vision;

import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes12.dex */
public final class ho1 {
    public static final int a;
    public static final int b;
    public static final Queue<byte[]> c;

    static {
        int iMax = Math.max(16384, 8192);
        a = iMax;
        int i = 131072 / iMax;
        b = i;
        c = new LinkedBlockingQueue(i);
    }

    public static byte[] a() {
        return b(a);
    }

    public static byte[] b(int i) {
        byte[] bArrPoll;
        return (i != a || (bArrPoll = c.poll()) == null) ? new byte[i] : bArrPoll;
    }

    public static void c(byte[] bArr) {
        if (bArr.length == a) {
            c.offer(bArr);
        }
    }
}
