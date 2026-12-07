package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class r8i {
    public final List<xc4> a;
    public PointF b;
    public boolean c;

    public r8i(PointF pointF, boolean z, List<xc4> list) {
        this.b = pointF;
        this.c = z;
        this.a = new ArrayList(list);
    }

    public List<xc4> a() {
        return this.a;
    }

    public PointF b() {
        return this.b;
    }

    public void c(r8i r8iVar, r8i r8iVar2, @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.c = r8iVar.d() || r8iVar2.d();
        if (r8iVar.a().size() != r8iVar2.a().size()) {
            p2b.c("Curves must have the same number of control points. Shape 1: " + r8iVar.a().size() + "\tShape 2: " + r8iVar2.a().size());
        }
        int iMin = Math.min(r8iVar.a().size(), r8iVar2.a().size());
        if (this.a.size() < iMin) {
            for (int size = this.a.size(); size < iMin; size++) {
                this.a.add(new xc4());
            }
        } else if (this.a.size() > iMin) {
            for (int size2 = this.a.size() - 1; size2 >= iMin; size2--) {
                List<xc4> list = this.a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFB = r8iVar.b();
        PointF pointFB2 = r8iVar2.b();
        f(eac.i(pointFB.x, pointFB2.x, f), eac.i(pointFB.y, pointFB2.y, f));
        for (int size3 = this.a.size() - 1; size3 >= 0; size3--) {
            xc4 xc4Var = r8iVar.a().get(size3);
            xc4 xc4Var2 = r8iVar2.a().get(size3);
            PointF pointFA = xc4Var.a();
            PointF pointFB3 = xc4Var.b();
            PointF pointFC = xc4Var.c();
            PointF pointFA2 = xc4Var2.a();
            PointF pointFB4 = xc4Var2.b();
            PointF pointFC2 = xc4Var2.c();
            this.a.get(size3).d(eac.i(pointFA.x, pointFA2.x, f), eac.i(pointFA.y, pointFA2.y, f));
            this.a.get(size3).e(eac.i(pointFB3.x, pointFB4.x, f), eac.i(pointFB3.y, pointFB4.y, f));
            this.a.get(size3).f(eac.i(pointFC.x, pointFC2.x, f), eac.i(pointFC.y, pointFC2.y, f));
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

    public r8i() {
        this.a = new ArrayList();
    }
}
