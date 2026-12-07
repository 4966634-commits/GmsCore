package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes7.dex */
public class mph extends ila<oph> {
    public final oph i;

    public mph(List<gla<oph>> list) {
        super(list);
        this.i = new oph();
    }

    @Override // com.oplus.aiunit.vision.jb1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public oph i(gla<oph> glaVar, float f) {
        oph ophVar;
        float f2;
        oph ophVar2 = glaVar.b;
        if (ophVar2 == null || (ophVar = glaVar.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        oph ophVar3 = ophVar2;
        oph ophVar4 = ophVar;
        uu6<A> uu6Var = this.e;
        if (uu6Var != 0) {
            f2 = f;
            oph ophVar5 = (oph) uu6Var.b(glaVar.g, glaVar.h.floatValue(), ophVar3, ophVar4, f2, e(), f());
            if (ophVar5 != null) {
                return ophVar5;
            }
        } else {
            f2 = f;
        }
        this.i.d(eac.i(ophVar3.b(), ophVar4.b(), f2), eac.i(ophVar3.c(), ophVar4.c(), f2));
        return this.i;
    }
}
