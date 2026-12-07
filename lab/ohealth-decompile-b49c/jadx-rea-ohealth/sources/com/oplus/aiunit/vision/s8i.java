package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class s8i {
    public final List<yc4> a;
    public PointF b;
    public boolean c;

    public s8i(PointF pointF, boolean z, List<yc4> list) {
        this.b = pointF;
        this.c = z;
        this.a = new ArrayList(list);
    }

    public List<yc4> a() {
        return this.a;
    }

    public PointF b() {
        return this.b;
    }

    public void c(s8i s8iVar, s8i s8iVar2, @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.c = s8iVar.d() || s8iVar2.d();
        if (s8iVar.a().size() != s8iVar2.a().size()) {
            t2b.c("Curves must have the same number of control points. Shape 1: " + s8iVar.a().size() + "\tShape 2: " + s8iVar2.a().size());
        }
        int iMin = Math.min(s8iVar.a().size(), s8iVar2.a().size());
        if (this.a.size() < iMin) {
            for (int size = this.a.size(); size < iMin; size++) {
                this.a.add(new yc4());
            }
        } else if (this.a.size() > iMin) {
            for (int size2 = this.a.size() - 1; size2 >= iMin; size2--) {
                List<yc4> list = this.a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFB = s8iVar.b();
        PointF pointFB2 = s8iVar2.b();
        f(fac.i(pointFB.x, pointFB2.x, f), fac.i(pointFB.y, pointFB2.y, f));
        for (int size3 = this.a.size() - 1; size3 >= 0; size3--) {
            yc4 yc4Var = s8iVar.a().get(size3);
            yc4 yc4Var2 = s8iVar2.a().get(size3);
            PointF pointFA = yc4Var.a();
            PointF pointFB3 = yc4Var.b();
            PointF pointFC = yc4Var.c();
            PointF pointFA2 = yc4Var2.a();
            PointF pointFB4 = yc4Var2.b();
            PointF pointFC2 = yc4Var2.c();
            this.a.get(size3).d(fac.i(pointFA.x, pointFA2.x, f), fac.i(pointFA.y, pointFA2.y, f));
            this.a.get(size3).e(fac.i(pointFB3.x, pointFB4.x, f), fac.i(pointFB3.y, pointFB4.y, f));
            this.a.get(size3).f(fac.i(pointFC.x, pointFC2.x, f), fac.i(pointFC.y, pointFC2.y, f));
        }
    }

    public boolean d() {
        return this.c;
    }

    public void e(boolean z) {
        this.c = z;
    }

    public void f(float f, float f2) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.b.set(f, f2);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.a.size() + "closed=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }

    public s8i() {
        this.a = new ArrayList();
    }
}
