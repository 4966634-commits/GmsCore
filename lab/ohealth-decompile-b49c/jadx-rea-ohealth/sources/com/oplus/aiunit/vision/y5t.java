package com.oplus.aiunit.vision;

import android.graphics.Point;
import androidx.annotation.NonNull;
import java.util.Iterator;

/* loaded from: classes3.dex */
public abstract class y5t {
    public static y5t f(@NonNull Iterable iterable, int i, int i2, float f) {
        Iterator it = iterable.iterator();
        int iMax = 0;
        int iMin = i;
        int iMin2 = i2;
        int iMax2 = 0;
        while (it.hasNext()) {
            Point point = (Point) it.next();
            iMin = Math.min(iMin, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax = Math.max(iMax, point.x);
            iMax2 = Math.max(iMax2, point.y);
        }
        float f2 = i;
        float f3 = i2;
        return new v5t((iMin + 0.0f) / f2, (iMin2 + 0.0f) / f3, (iMax + 0.0f) / f2, (iMax2 + 0.0f) / f3, 0.0f);
    }

    public abstract float a();

    public abstract float b();

    public abstract float c();

    public abstract float d();

    public abstract float e();
}
