package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes7.dex */
public class ry7 extends ila<Float> {
    public ry7(List<gla<Float>> list) {
        super(list);
    }

    public float p() {
        return q(b(), d());
    }

    public float q(gla<Float> glaVar, float f) {
        float f2;
        if (glaVar.b == null || glaVar.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        uu6<A> uu6Var = this.e;
        if (uu6Var != 0) {
            f2 = f;
            Float f3 = (Float) uu6Var.b(glaVar.g, glaVar.h.floatValue(), glaVar.b, glaVar.c, f2, e(), f());
            if (f3 != null) {
                return f3.floatValue();
            }
        } else {
            f2 = f;
        }
        return eac.i(glaVar.g(), glaVar.d(), f2);
    }

    @Override // com.oplus.aiunit.vision.jb1
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float i(gla<Float> glaVar, float f) {
        return Float.valueOf(q(glaVar, f));
    }
}
