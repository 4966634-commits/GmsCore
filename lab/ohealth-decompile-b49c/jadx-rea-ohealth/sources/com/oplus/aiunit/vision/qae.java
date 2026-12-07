package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* loaded from: classes7.dex */
public class qae extends ila<PointF> {
    public final PointF i;
    public final float[] j;
    public final PathMeasure k;
    public oae l;

    public qae(List<? extends gla<PointF>> list) {
        super(list);
        this.i = new PointF();
        this.j = new float[2];
        this.k = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.jb1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF i(gla<PointF> glaVar, float f) {
        float f2;
        oae oaeVar = (oae) glaVar;
        Path pathK = oaeVar.k();
        if (pathK == null) {
            return glaVar.b;
        }
        uu6<A> uu6Var = this.e;
        if (uu6Var != 0) {
            f2 = f;
            PointF pointF = (PointF) uu6Var.b(oaeVar.g, oaeVar.h.floatValue(), (PointF) oaeVar.b, (PointF) oaeVar.c, e(), f2, f());
            if (pointF != null) {
                return pointF;
            }
        } else {
            f2 = f;
        }
        if (this.l != oaeVar) {
            this.k.setPath(pathK, false);
            this.l = oaeVar;
        }
        PathMeasure pathMeasure = this.k;
        pathMeasure.getPosTan(pathMeasure.getLength() * f2, this.j, null);
        PointF pointF2 = this.i;
        float[] fArr = this.j;
        pointF2.set(fArr[0], fArr[1]);
        return this.i;
    }
}
