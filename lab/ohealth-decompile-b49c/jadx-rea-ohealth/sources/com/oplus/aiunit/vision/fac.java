package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.FloatRange;
import androidx.camera.video.AudioStats;
import java.util.List;

/* loaded from: classes9.dex */
public class fac {
    public static final PointF a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static int c(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    public static boolean d(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static int e(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    public static int f(float f, float f2) {
        return g((int) f, (int) f2);
    }

    public static int g(int i, int i2) {
        return i - (i2 * e(i, i2));
    }

    public static void h(s8i s8iVar, Path path) {
        Path path2;
        path.reset();
        PointF pointFB = s8iVar.b();
        path.moveTo(pointFB.x, pointFB.y);
        a.set(pointFB.x, pointFB.y);
        int i = 0;
        while (i < s8iVar.a().size()) {
            yc4 yc4Var = s8iVar.a().get(i);
            PointF pointFA = yc4Var.a();
            PointF pointFB2 = yc4Var.b();
            PointF pointFC = yc4Var.c();
            PointF pointF = a;
            if (pointFA.equals(pointF) && pointFB2.equals(pointFC)) {
                path.lineTo(pointFC.x, pointFC.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFA.x, pointFA.y, pointFB2.x, pointFB2.y, pointFC.x, pointFC.y);
            }
            pointF.set(pointFC.x, pointFC.y);
            i++;
            path = path2;
        }
        Path path3 = path;
        if (s8iVar.d()) {
            path3.close();
        }
    }

    public static float i(float f, float f2, @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f3) {
        return f + (f3 * (f2 - f));
    }

    public static int j(int i, int i2, @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        return (int) (i + (f * (i2 - i)));
    }

    public static void k(xka xkaVar, int i, List<xka> list, xka xkaVar2, bla blaVar) {
        if (xkaVar.c(blaVar.getName(), i)) {
            list.add(xkaVar2.a(blaVar.getName()).i(blaVar));
        }
    }
}
