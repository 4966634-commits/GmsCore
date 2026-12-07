package com.oplus.aiunit.vision;

import com.google.zxing.NotFoundException;

/* loaded from: classes9.dex */
public abstract class a1 extends d1 {
    public a1(ul1 ul1Var) {
        super(ul1Var);
    }

    @Override // com.oplus.aiunit.vision.w7
    public String d() throws NotFoundException {
        if (c().l() != 60) {
            throw NotFoundException.getNotFoundInstance();
        }
        StringBuilder sb = new StringBuilder();
        f(sb, 5);
        j(sb, 45, 15);
        return sb.toString();
    }
}
