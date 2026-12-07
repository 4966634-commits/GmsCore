package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* loaded from: classes9.dex */
public class rae extends jla<PointF> {
    public final PointF i;
    public final float[] j;
    public final float[] k;
    public final PathMeasure l;
    public pae m;

    public rae(List<? extends hla<PointF>> list) {
        super(list);
        this.i = new PointF();
        this.j = new float[2];
        this.k = new float[2];
        this.l = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.ib1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF i(hla<PointF> hlaVar, float f) {
        float f2;
        pae paeVar = (pae) hlaVar;
        Path pathK = paeVar.k();
        if (pathK == null) {
            return hlaVar.b;
        }
        y5b<A> y5bVar = this.e;
        if (y5bVar != 0) {
            f2 = f;
            PointF pointF = (PointF) y5bVar.b(paeVar.g, paeVar.h.floatValue(), (PointF) paeVar.b, (PointF) paeVar.c, e(), f2, f());
            if (pointF != null) {
                return pointF;
            }
        } else {
            f2 = f;
        }
        if (this.m != paeVar) {
            this.l.setPath(pathK, false);
            this.m = paeVar;
        }
        float length = this.l.getLength();
        float f3 = f2 * length;
        this.l.getPosTan(f3, this.j, this.k);
        PointF pointF2 = this.i;
        float[] fArr = this.j;
        pointF2.set(fArr[0], fArr[1]);
        if (f3 < 0.0f) {
            PointF pointF3 = this.i;
            float[] fArr2 = this.k;
            pointF3.offset(fArr2[0] * f3, fArr2[1] * f3);
        } else if (f3 > length) {
            PointF pointF4 = this.i;
            float[] fArr3 = this.k;
            float f4 = f3 - length;
            pointF4.offset(fArr3[0] * f4, fArr3[1] * f4);
        }
        return this.i;
    }
}
