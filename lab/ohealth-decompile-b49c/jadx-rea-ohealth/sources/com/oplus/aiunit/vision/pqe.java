package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes7.dex */
public class pqe extends ila<PointF> {
    public final PointF i;

    public pqe(List<gla<PointF>> list) {
        super(list);
        this.i = new PointF();
    }

    @Override // com.oplus.aiunit.vision.jb1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF i(gla<PointF> glaVar, float f) {
        return j(glaVar, f, f, f);
    }

    @Override // com.oplus.aiunit.vision.jb1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF j(gla<PointF> glaVar, float f, float f2, float f3) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = glaVar.b;
        if (pointF3 == null || (pointF = glaVar.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        uu6<A> uu6Var = this.e;
        if (uu6Var != 0 && (pointF2 = (PointF) uu6Var.b(glaVar.g, glaVar.h.floatValue(), pointF4, pointF5, f, e(), f())) != null) {
            return pointF2;
        }
        PointF pointF6 = this.i;
        float f4 = pointF4.x;
        float f5 = f4 + (f2 * (pointF5.x - f4));
        float f6 = pointF4.y;
        pointF6.set(f5, f6 + (f3 * (pointF5.y - f6)));
        return this.i;
    }
}
