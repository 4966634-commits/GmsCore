package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes9.dex */
public class nph extends jla<pph> {
    public final pph i;

    public nph(List<hla<pph>> list) {
        super(list);
        this.i = new pph();
    }

    @Override // com.oplus.aiunit.vision.ib1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public pph i(hla<pph> hlaVar, float f) {
        pph pphVar;
        float f2;
        pph pphVar2 = hlaVar.b;
        if (pphVar2 == null || (pphVar = hlaVar.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        pph pphVar3 = pphVar2;
        pph pphVar4 = pphVar;
        y5b<A> y5bVar = this.e;
        if (y5bVar != 0) {
            f2 = f;
            pph pphVar5 = (pph) y5bVar.b(hlaVar.g, hlaVar.h.floatValue(), pphVar3, pphVar4, f2, e(), f());
            if (pphVar5 != null) {
                return pphVar5;
            }
        } else {
            f2 = f;
        }
        this.i.d(fac.i(pphVar3.b(), pphVar4.b(), f2), fac.i(pphVar3.c(), pphVar4.c(), f2));
        return this.i;
    }
}
