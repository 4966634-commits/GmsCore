package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Log;

/* loaded from: classes7.dex */
public class q13 extends mxe {
    public static final String b = "q13";

    @Override // com.oplus.aiunit.vision.mxe
    public float c(zpi zpiVar, zpi zpiVar2) {
        if (zpiVar.i <= 0 || zpiVar.j <= 0) {
            return 0.0f;
        }
        zpi zpiVarF = zpiVar.f(zpiVar2);
        float fPow = (zpiVarF.i * 1.0f) / zpiVar.i;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f = ((zpiVarF.i * 1.0f) / zpiVar2.i) + ((zpiVarF.j * 1.0f) / zpiVar2.j);
        return fPow * ((1.0f / f) / f);
    }

    @Override // com.oplus.aiunit.vision.mxe
    public Rect d(zpi zpiVar, zpi zpiVar2) {
        zpi zpiVarF = zpiVar.f(zpiVar2);
        Log.i(b, "Preview: " + zpiVar + "; Scaled: " + zpiVarF + "; Want: " + zpiVar2);
        int i = (zpiVarF.i - zpiVar2.i) / 2;
        int i2 = (zpiVarF.j - zpiVar2.j) / 2;
        return new Rect(-i, -i2, zpiVarF.i - i, zpiVarF.j - i2);
    }
}
