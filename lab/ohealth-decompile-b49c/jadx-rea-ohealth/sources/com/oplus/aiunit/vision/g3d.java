package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class g3d {
    public static int a(float f) {
        return Float.floatToIntBits(f);
    }

    public static int b(float f) {
        return Float.floatToRawIntBits(f);
    }

    public static float c(int i) {
        return Float.intBitsToFloat(i & (-16777217));
    }
}
