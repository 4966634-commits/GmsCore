package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes9.dex */
public class tf3 extends jla<Integer> {
    public tf3(List<hla<Integer>> list) {
        super(list);
    }

    public int q() {
        return r(b(), d());
    }

    public int r(hla<Integer> hlaVar, float f) {
        float f2;
        Float f3;
        if (hlaVar.b == null || hlaVar.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        y5b<A> y5bVar = this.e;
        if (y5bVar == 0 || (f3 = hlaVar.h) == null) {
            f2 = f;
        } else {
            f2 = f;
            Integer num = (Integer) y5bVar.b(hlaVar.g, f3.floatValue(), hlaVar.b, hlaVar.c, f2, e(), f());
            if (num != null) {
                return num.intValue();
            }
        }
        return wb8.c(fac.b(f2, 0.0f, 1.0f), hlaVar.b.intValue(), hlaVar.c.intValue());
    }

    @Override // com.oplus.aiunit.vision.ib1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Integer i(hla<Integer> hlaVar, float f) {
        return Integer.valueOf(r(hlaVar, f));
    }
}
