package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzjt;

/* loaded from: classes3.dex */
public abstract class pzr {
    public static volatile int b = 100;
    public int a;

    public static int a(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long b(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static pzr c(byte[] bArr, int i, int i2, boolean z) {
        b0s b0sVar = new b0s(bArr, i2);
        try {
            b0sVar.d(i2);
            return b0sVar;
        } catch (zzjt e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract int d(int i) throws zzjt;

    public abstract int e();

    public pzr() {
        this.a = b;
    }
}
