package com.oplus.aiunit.vision;

import com.badlogic.gdx.math.Vector2;

/* loaded from: classes9.dex */
public final class cd8 {
    public static final Vector2 a = new Vector2();
    public static final Vector2 b = new Vector2();
    public static final Vector2 c = new Vector2();

    public static boolean a(float[] fArr, int i, int i2) {
        if (i2 <= 2) {
            return false;
        }
        int i3 = i2 + i;
        int i4 = i3 - 2;
        float f = fArr[i4];
        float f2 = fArr[i3 - 1];
        float f3 = 0.0f;
        while (i <= i4) {
            float f4 = fArr[i];
            float f5 = fArr[i + 1];
            f3 += (f * f5) - (f2 * f4);
            i += 2;
            f = f4;
            f2 = f5;
        }
        return f3 < 0.0f;
    }
}
