package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes9.dex */
public class mda extends jla<Integer> {
    public mda(List<hla<Integer>> list) {
        super(list);
    }

    public int q() {
        return r(b(), d());
    }

    public int r(hla<Integer> hlaVar, float f) {
        float f2;
        if (hlaVar.b == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int iH = hlaVar.c == null ? hlaVar.h() : hlaVar.e();
        y5b<A> y5bVar = this.e;
        if (y5bVar != 0) {
            f2 = f;
            Integer num = (Integer) y5bVar.b(hlaVar.g, hlaVar.h.floatValue(), hlaVar.b, Integer.valueOf(iH), f2, e(), f());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f2 = f;
        }
        return fac.j(hlaVar.h(), iH, f2);
    }

    @Override // com.oplus.aiunit.vision.ib1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Integer i(hla<Integer> hlaVar, float f) {
        return Integer.valueOf(r(hlaVar, f));
    }
}
