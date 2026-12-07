package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes9.dex */
public class wi8 extends jla<ui8> {
    public final ui8 i;

    public wi8(List<hla<ui8>> list) {
        super(list);
        int iMax = 0;
        for (int i = 0; i < list.size(); i++) {
            ui8 ui8Var = list.get(i).b;
            if (ui8Var != null) {
                iMax = Math.max(iMax, ui8Var.f());
            }
        }
        this.i = new ui8(new float[iMax], new int[iMax]);
    }

    @Override // com.oplus.aiunit.vision.ib1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public ui8 i(hla<ui8> hlaVar, float f) {
        this.i.g(hlaVar.b, hlaVar.c, f);
        return this.i;
    }
}
