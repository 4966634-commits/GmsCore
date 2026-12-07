package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class uqe {
    public final float[] a;
    public final float[] b;
    public final short[] c;
    public final e9n d;

    public uqe(e9n e9nVar, float[] fArr, short[] sArr) {
        this.d = e9nVar;
        this.b = fArr;
        this.c = sArr;
        float[] fArr2 = new float[fArr.length];
        this.a = fArr2;
        float f = e9nVar.b;
        float f2 = e9nVar.c;
        float f3 = e9nVar.d - f;
        float f4 = e9nVar.e - f2;
        int i = e9nVar.f;
        int i2 = e9nVar.g;
        int length = fArr.length;
        for (int i3 = 0; i3 < length; i3 += 2) {
            fArr2[i3] = ((fArr[i3] / i) * f3) + f;
            int i4 = i3 + 1;
            fArr2[i4] = ((1.0f - (fArr[i4] / i2)) * f4) + f2;
        }
    }
}
