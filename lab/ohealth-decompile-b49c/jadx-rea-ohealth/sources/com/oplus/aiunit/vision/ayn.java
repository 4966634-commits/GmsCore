package com.oplus.aiunit.vision;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;

/* loaded from: classes9.dex */
public final class ayn {
    public static final int[] c = {1, 1, 2};
    public final yxn a = new yxn();
    public final zxn b = new zxn();

    public m2h a(int i, ul1 ul1Var, int i2) throws NotFoundException {
        int[] iArrN = byn.n(ul1Var, i2, false, c);
        try {
            return this.b.b(i, ul1Var, iArrN);
        } catch (ReaderException unused) {
            return this.a.b(i, ul1Var, iArrN);
        }
    }
}
