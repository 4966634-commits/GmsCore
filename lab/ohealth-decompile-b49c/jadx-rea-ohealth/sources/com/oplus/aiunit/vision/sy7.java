package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes9.dex */
public class sy7 extends jla<Float> {
    public sy7(List<hla<Float>> list) {
        super(list);
    }

    public float q() {
        return r(b(), d());
    }

    public float r(hla<Float> hlaVar, float f) {
        float f2;
        if (hlaVar.b == null || hlaVar.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        y5b<A> y5bVar = this.e;
        if (y5bVar != 0) {
            f2 = f;
            Float f3 = (Float) y5bVar.b(hlaVar.g, hlaVar.h.floatValue(), hlaVar.b, hlaVar.c, f2, e(), f());
            if (f3 != null) {
                return f3.floatValue();
            }
        } else {
            f2 = f;
        }
        return fac.i(hlaVar.g(), hlaVar.d(), f2);
    }

    @Override // com.oplus.aiunit.vision.ib1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Float i(hla<Float> hlaVar, float f) {
        return Float.valueOf(r(hlaVar, f));
    }
}
