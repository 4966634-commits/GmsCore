package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes4.dex */
public class x21 {
    public final d31 a;

    @Nullable
    public final Rect b;

    @Nullable
    public final Point[] c;

    public x21(@NonNull d31 d31Var, @Nullable Matrix matrix) {
        this.a = (d31) ise.l(d31Var);
        Rect rectC = d31Var.c();
        if (rectC != null && matrix != null) {
            ei3.c(rectC, matrix);
        }
        this.b = rectC;
        Point[] pointArrD = d31Var.d();
        if (pointArrD != null && matrix != null) {
            ei3.b(pointArrD, matrix);
        }
        this.c = pointArrD;
    }

    @Nullable
    public Point[] a() {
        return this.c;
    }

    public int b() {
        int format = this.a.getFormat();
        if (format > 4096 || format == 0) {
            return -1;
        }
        return format;
    }

    @Nullable
    public String c() {
        return this.a.a();
    }

    public int d() {
        return this.a.b();
    }
}
