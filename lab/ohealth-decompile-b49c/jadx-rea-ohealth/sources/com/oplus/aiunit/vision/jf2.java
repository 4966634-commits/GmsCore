package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.MainThread;

@MainThread
/* loaded from: classes9.dex */
public class jf2 {
    public Path a;

    public static final class b {
        public static final jf2 a = new jf2();
    }

    public static jf2 a() {
        return b.a;
    }

    public Path b(Rect rect, float f) {
        return c(new RectF(rect), f);
    }

    public Path c(RectF rectF, float f) {
        return og2.a(this.a, rectF, f);
    }

    public jf2() {
        this.a = new Path();
    }
}
