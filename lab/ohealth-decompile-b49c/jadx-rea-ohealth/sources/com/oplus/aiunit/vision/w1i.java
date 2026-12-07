package com.oplus.aiunit.vision;

import java.util.Random;

/* loaded from: classes12.dex */
public class w1i {
    public static final Object e = new Object();
    public static volatile w1i f;
    public volatile long a;
    public long b = 1;
    public long c = 2305843009213693951L;
    public long d = -1;

    public w1i() {
        this.a = 0L;
        this.a = Math.abs(new Random(System.currentTimeMillis()).nextLong());
    }

    public static w1i b() {
        if (f == null) {
            synchronized (e) {
                try {
                    if (f == null) {
                        f = new w1i();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public long a() {
        long j;
        synchronized (e) {
            try {
                long j2 = this.d + 1;
                this.d = j2;
                if (j2 > this.c) {
                    this.d = this.b;
                }
                j = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j;
    }
}
