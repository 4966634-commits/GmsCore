package com.oplus.aiunit.vision;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;

/* loaded from: classes9.dex */
public final class y0 extends c1 {
    public y0(ul1 ul1Var) {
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
        sb.append("(393");
        sb.append(iF);
        sb.append(')');
        int iF2 = b().f(50, 10);
        if (iF2 / 100 == 0) {
            sb.append('0');
        }
        if (iF2 / 10 == 0) {
            sb.append('0');
        }
        sb.append(iF2);
        sb.append(b().c(60, null).b());
        return sb.toString();
    }
}
