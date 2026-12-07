package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class jp6 {
    public short[] b;
    public float[] c;
    public int d;
    public final mfi a = new mfi();
    public final gda e = new gda();
    public final mfi f = new mfi();

    public static int b(float f, float f2, float f3, float f4, float f5, float f6) {
        return (int) Math.signum((f * (f6 - f4)) + (f3 * (f2 - f6)) + (f5 * (f4 - f2)));
    }

    public final int a(int i) {
        short[] sArr = this.b;
        int i2 = sArr[i(i)] * 2;
        int i3 = sArr[i] * 2;
        int i4 = sArr[h(i)] * 2;
        float[] fArr = this.c;
        return b(fArr[i2], fArr[i2 + 1], fArr[i3], fArr[i3 + 1], fArr[i4], fArr[i4 + 1]);
    }

    public mfi c(float[] fArr) {
        return d(fArr, 0, fArr.length);
    }

    public mfi d(float[] fArr, int i, int i2) {
        this.c = fArr;
        int i3 = i2 / 2;
        this.d = i3;
        int i4 = i / 2;
        mfi mfiVar = this.a;
        mfiVar.b();
        mfiVar.c(i3);
        mfiVar.b = i3;
        short[] sArr = mfiVar.a;
        this.b = sArr;
        if (cd8.a(fArr, i, i2)) {
            for (short s = 0; s < i3; s = (short) (s + 1)) {
                sArr[s] = (short) (i4 + s);
            }
        } else {
            int i5 = i3 - 1;
            for (int i6 = 0; i6 < i3; i6++) {
                sArr[i6] = (short) ((i4 + i5) - i6);
            }
        }
        gda gdaVar = this.e;
        gdaVar.d();
        gdaVar.e(i3);
        for (int i7 = 0; i7 < i3; i7++) {
            gdaVar.a(a(i7));
        }
        mfi mfiVar2 = this.f;
        mfiVar2.b();
        mfiVar2.c(Math.max(0, i3 - 2) * 3);
        j();
        return mfiVar2;
    }

    public final void e(int i) {
        short[] sArr = this.b;
        mfi mfiVar = this.f;
        mfiVar.a(sArr[i(i)]);
        mfiVar.a(sArr[i]);
        mfiVar.a(sArr[h(i)]);
        this.a.d(i);
        this.e.g(i);
        this.d--;
    }

    public final int f() {
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (g(i2)) {
                return i2;
            }
        }
        int[] iArr = this.e.a;
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] != -1) {
                return i3;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean g(int i) {
        float f;
        float f2;
        int i2;
        float f3;
        int[] iArr = this.e.a;
        if (iArr[i] == -1) {
            return false;
        }
        int i3 = i(i);
        int iH = h(i);
        short[] sArr = this.b;
        int i4 = sArr[i3] * 2;
        int i5 = sArr[i] * 2;
        int i6 = sArr[iH] * 2;
        float[] fArr = this.c;
        float f4 = fArr[i4];
        int i7 = 1;
        float f5 = fArr[i4 + 1];
        float f6 = fArr[i5];
        float f7 = fArr[i5 + 1];
        float f8 = fArr[i6];
        float f9 = fArr[i6 + 1];
        int iH2 = h(iH);
        while (iH2 != i3) {
            if (iArr[iH2] != i7) {
                int i8 = sArr[iH2] * 2;
                float f10 = fArr[i8];
                float f11 = fArr[i8 + i7];
                float f12 = f4;
                i2 = i7;
                float f13 = f8;
                float f14 = f9;
                int iB = b(f13, f14, f12, f5, f10, f11);
                f8 = f13;
                f4 = f12;
                f9 = f14;
                f3 = f5;
                if (iB >= 0) {
                    float f15 = f6;
                    float f16 = f7;
                    int iB2 = b(f4, f3, f15, f16, f10, f11);
                    f = f15;
                    f2 = f16;
                    if (iB2 >= 0 && b(f, f2, f8, f9, f10, f11) >= 0) {
                        return false;
                    }
                } else {
                    f = f6;
                    f2 = f7;
                }
            } else {
                f = f6;
                f2 = f7;
                i2 = i7;
                f3 = f5;
            }
            iH2 = h(iH2);
            f5 = f3;
            f6 = f;
            f7 = f2;
            i7 = i2;
        }
        return i7;
    }

    public final int h(int i) {
        return (i + 1) % this.d;
    }

    public final int i(int i) {
        if (i == 0) {
            i = this.d;
        }
        return i - 1;
    }

    public final void j() {
        int i;
        int[] iArr = this.e.a;
        while (true) {
            i = this.d;
            int i2 = 0;
            if (i <= 3) {
                break;
            }
            int iF = f();
            e(iF);
            int i3 = i(iF);
            if (iF != this.d) {
                i2 = iF;
            }
            iArr[i3] = a(i3);
            iArr[i2] = a(i2);
        }
        if (i == 3) {
            mfi mfiVar = this.f;
            short[] sArr = this.b;
            mfiVar.a(sArr[0]);
            mfiVar.a(sArr[1]);
            mfiVar.a(sArr[2]);
        }
    }
}
