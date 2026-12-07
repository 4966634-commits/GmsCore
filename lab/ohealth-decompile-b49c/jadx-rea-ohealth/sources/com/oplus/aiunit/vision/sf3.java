package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes7.dex */
public class sf3 extends ila<Integer> {
    public sf3(List<gla<Integer>> list) {
        super(list);
    }

    public int p() {
        return q(b(), d());
    }

    public int q(gla<Integer> glaVar, float f) {
        float f2;
        if (glaVar.b == null || glaVar.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        uu6<A> uu6Var = this.e;
        if (uu6Var != 0) {
            f2 = f;
            Integer num = (Integer) uu6Var.b(glaVar.g, glaVar.h.floatValue(), glaVar.b, glaVar.c, f2, e(), f());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f2 = f;
        }
        return vb8.c(eac.b(f2, 0.0f, 1.0f), glaVar.b.intValue(), glaVar.c.intValue());
    }

    @Override // com.oplus.aiunit.vision.jb1
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer i(gla<Integer> glaVar, float f) {
        return Integer.valueOf(q(glaVar, f));
    }
}
