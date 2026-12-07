package com.oplus.aiunit.vision;

/* loaded from: classes11.dex */
public class vxi {
    public static int a(float f) {
        if (f >= 20.0f) {
            return 0;
        }
        return (f < 10.0f || f >= 20.0f) ? -2 : -1;
    }

    public static int b(long j, float f) {
        if (j > 0) {
            if (f <= 60.0f || f > 70.0f) {
                return f > 70.0f ? 2 : 0;
            }
            return 1;
        }
        if (f <= 80.0f || f > 90.0f) {
            return f > 90.0f ? 2 : 0;
        }
        return 1;
    }

    public static int c(float f) {
        if (f < 10.0f) {
            return -1;
        }
        return f > 30.0f ? 1 : 0;
    }

    public static int d(long j) {
        if (j < 20) {
            return 0;
        }
        return j <= 40 ? 1 : 2;
    }

    public static int e(int i) {
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 3;
        }
        return i == 4 ? 2 : 4;
    }
}
