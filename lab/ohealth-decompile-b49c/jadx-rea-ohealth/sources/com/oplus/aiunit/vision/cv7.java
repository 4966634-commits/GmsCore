package com.oplus.aiunit.vision;

import android.graphics.Rect;

/* loaded from: classes7.dex */
public class cv7 extends mxe {
    public static float e(float f) {
        return f < 1.0f ? 1.0f / f : f;
    }

    @Override // com.oplus.aiunit.vision.mxe
    public float c(zpi zpiVar, zpi zpiVar2) {
        int i = zpiVar.i;
        if (i <= 0 || zpiVar.j <= 0) {
            return 0.0f;
        }
        float fE = (1.0f / e((i * 1.0f) / zpiVar2.i)) / e((zpiVar.j * 1.0f) / zpiVar2.j);
        float fE2 = e(((zpiVar.i * 1.0f) / zpiVar.j) / ((zpiVar2.i * 1.0f) / zpiVar2.j));
        return fE * (((1.0f / fE2) / fE2) / fE2);
    }

    @Override // com.oplus.aiunit.vision.mxe
    public Rect d(zpi zpiVar, zpi zpiVar2) {
        return new Rect(0, 0, zpiVar2.i, zpiVar2.j);
    }
}
