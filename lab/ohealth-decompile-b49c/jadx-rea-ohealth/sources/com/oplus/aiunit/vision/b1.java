package com.oplus.aiunit.vision;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;

/* loaded from: classes9.dex */
public final class b1 extends c1 {
    public b1(ul1 ul1Var) {
        super(ul1Var);
    }

    @Override // com.oplus.aiunit.vision.w7
    public String d() throws NotFoundException, FormatException {
        StringBuilder sb = new StringBuilder();
        sb.append("(01)");
        int length = sb.length();
        sb.append(b().f(4, 4));
        g(sb, 8, length);
        return b().a(sb, 48);
    }
}
