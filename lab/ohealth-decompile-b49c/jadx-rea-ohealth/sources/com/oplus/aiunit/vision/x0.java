package com.oplus.aiunit.vision;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;

/* loaded from: classes9.dex */
public final class x0 extends c1 {
    public x0(ul1 ul1Var) {
        super(ul1Var);
    }

    @Override // com.oplus.aiunit.vision.w7
    public String d() throws NotFoundException, FormatException {
        if (c().l() < 48) {
            throw NotFoundException.getNotFoundInstance();
        }
        StringBuilder sb = new StringBuilder();
        f(sb, 8);
        int iF = b().f(48, 2);
        sb.append("(392");
        sb.append(iF);
        sb.append(')');
        sb.append(b().c(50, null).b());
        return sb.toString();
    }
}
