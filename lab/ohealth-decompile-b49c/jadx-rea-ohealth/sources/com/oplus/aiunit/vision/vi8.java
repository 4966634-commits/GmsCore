package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes7.dex */
public class vi8 extends ila<ti8> {
    public final ti8 i;

    public vi8(List<gla<ti8>> list) {
        super(list);
        ti8 ti8Var = list.get(0).b;
        int iE = ti8Var != null ? ti8Var.e() : 0;
        this.i = new ti8(new float[iE], new int[iE]);
    }

    @Override // com.oplus.aiunit.vision.jb1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public ti8 i(gla<ti8> glaVar, float f) {
        this.i.f(glaVar.b, glaVar.c, f);
        return this.i;
    }
}
