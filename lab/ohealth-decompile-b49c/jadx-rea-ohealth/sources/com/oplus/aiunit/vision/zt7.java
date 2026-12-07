package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Log;

/* loaded from: classes7.dex */
public class zt7 extends mxe {
    public static final String b = "zt7";

    @Override // com.oplus.aiunit.vision.mxe
    public float c(zpi zpiVar, zpi zpiVar2) {
        if (zpiVar.i <= 0 || zpiVar.j <= 0) {
            return 0.0f;
        }
        zpi zpiVarH = zpiVar.h(zpiVar2);
        float fPow = (zpiVarH.i * 1.0f) / zpiVar.i;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f = ((zpiVar2.i * 1.0f) / zpiVarH.i) * ((zpiVar2.j * 1.0f) / zpiVarH.j);
        return fPow * (((1.0f / f) / f) / f);
    }

    @Override // com.oplus.aiunit.vision.mxe
    public Rect d(zpi zpiVar, zpi zpiVar2) {
        zpi zpiVarH = zpiVar.h(zpiVar2);
        Log.i(b, "Preview: " + zpiVar + "; Scaled: " + zpiVarH + "; Want: " + zpiVar2);
        int i = (zpiVarH.i - zpiVar2.i) / 2;
        int i2 = (zpiVarH.j - zpiVar2.j) / 2;
        return new Rect(-i, -i2, zpiVarH.i - i, zpiVarH.j - i2);
    }
}
