package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes9.dex */
public class qqe extends jla<PointF> {
    public final PointF i;

    public qqe(List<hla<PointF>> list) {
        super(list);
        this.i = new PointF();
    }

    @Override // com.oplus.aiunit.vision.ib1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF i(hla<PointF> hlaVar, float f) {
        return j(hlaVar, f, f, f);
    }

    @Override // com.oplus.aiunit.vision.ib1
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF j(hla<PointF> hlaVar, float f, float f2, float f3) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = hlaVar.b;
        if (pointF3 == null || (pointF = hlaVar.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        y5b<A> y5bVar = this.e;
        if (y5bVar != 0 && (pointF2 = (PointF) y5bVar.b(hlaVar.g, hlaVar.h.floatValue(), pointF4, pointF5, f, e(), f())) != null) {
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
