package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.glutils.HdpiMode;

/* loaded from: classes9.dex */
public class fp8 {
    public static HdpiMode a = HdpiMode.Logical;

    public static void a(int i, int i2, int i3, int i4) {
        if (a != HdpiMode.Logical || (ec8.b.getWidth() == ec8.b.d() && ec8.b.getHeight() == ec8.b.h())) {
            ec8.g.l(i, i2, i3, i4);
        } else {
            ec8.g.l(b(i), c(i2), b(i3), c(i4));
        }
    }

    public static int b(int i) {
        return (int) ((i * ec8.b.d()) / ec8.b.getWidth());
    }

    public static int c(int i) {
        return (int) ((i * ec8.b.h()) / ec8.b.getHeight());
    }
}
