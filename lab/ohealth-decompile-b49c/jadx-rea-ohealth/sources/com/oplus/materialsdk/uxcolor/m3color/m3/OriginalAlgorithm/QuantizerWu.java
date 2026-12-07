package com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm;

import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.e5f;
import com.oplus.aiunit.vision.f5f;
import com.oplus.aiunit.vision.yg3;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class QuantizerWu {
    public int[] a;
    public int[] b;
    public int[] c;
    public int[] d;
    public double[] e;
    public b[] f;

    public enum Direction {
        RED,
        GREEN,
        BLUE
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Direction.values().length];
            a = iArr;
            try {
                iArr[Direction.RED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Direction.GREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Direction.BLUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static final class c {
        public int a;

        public c(int i, int i2) {
            this.a = i2;
        }
    }

    public static final class d {
        public int a;
        public double b;

        public d(int i, double d) {
            this.a = i;
            this.b = d;
        }
    }

    public static int a(b bVar, Direction direction, int[] iArr) {
        int i;
        int i2;
        int i3 = a.a[direction.ordinal()];
        if (i3 == 1) {
            i = (-iArr[g(bVar.a, bVar.d, bVar.f)]) + iArr[g(bVar.a, bVar.d, bVar.e)] + iArr[g(bVar.a, bVar.c, bVar.f)];
            i2 = iArr[g(bVar.a, bVar.c, bVar.e)];
        } else if (i3 == 2) {
            i = (-iArr[g(bVar.b, bVar.c, bVar.f)]) + iArr[g(bVar.b, bVar.c, bVar.e)] + iArr[g(bVar.a, bVar.c, bVar.f)];
            i2 = iArr[g(bVar.a, bVar.c, bVar.e)];
        } else {
            if (i3 != 3) {
                throw new IllegalArgumentException("unexpected direction " + direction);
            }
            i = (-iArr[g(bVar.b, bVar.d, bVar.e)]) + iArr[g(bVar.b, bVar.c, bVar.e)] + iArr[g(bVar.a, bVar.d, bVar.e)];
            i2 = iArr[g(bVar.a, bVar.c, bVar.e)];
        }
        return i - i2;
    }

    public static int g(int i, int i2, int i3) {
        return (i << 10) + (i << 6) + i + (i2 << 5) + i2 + i3;
    }

    public static int j(b bVar, Direction direction, int i, int[] iArr) {
        int i2;
        int i3;
        int i4 = a.a[direction.ordinal()];
        if (i4 == 1) {
            i2 = (iArr[g(i, bVar.d, bVar.f)] - iArr[g(i, bVar.d, bVar.e)]) - iArr[g(i, bVar.c, bVar.f)];
            i3 = iArr[g(i, bVar.c, bVar.e)];
        } else if (i4 == 2) {
            i2 = (iArr[g(bVar.b, i, bVar.f)] - iArr[g(bVar.b, i, bVar.e)]) - iArr[g(bVar.a, i, bVar.f)];
            i3 = iArr[g(bVar.a, i, bVar.e)];
        } else {
            if (i4 != 3) {
                throw new IllegalArgumentException("unexpected direction " + direction);
            }
            i2 = (iArr[g(bVar.b, bVar.d, i)] - iArr[g(bVar.b, bVar.c, i)]) - iArr[g(bVar.a, bVar.d, i)];
            i3 = iArr[g(bVar.a, bVar.c, i)];
        }
        return i2 + i3;
    }

    public static int l(b bVar, int[] iArr) {
        return ((((((iArr[g(bVar.b, bVar.d, bVar.f)] - iArr[g(bVar.b, bVar.d, bVar.e)]) - iArr[g(bVar.b, bVar.c, bVar.f)]) + iArr[g(bVar.b, bVar.c, bVar.e)]) - iArr[g(bVar.a, bVar.d, bVar.f)]) + iArr[g(bVar.a, bVar.d, bVar.e)]) + iArr[g(bVar.a, bVar.c, bVar.f)]) - iArr[g(bVar.a, bVar.c, bVar.e)];
    }

    public void b(Map<Integer, Integer> map) {
        this.a = new int[35937];
        this.b = new int[35937];
        this.c = new int[35937];
        this.d = new int[35937];
        this.e = new double[35937];
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            int iO = yg3.o(iIntValue);
            int iH = yg3.h(iIntValue);
            int iF = yg3.f(iIntValue);
            int iG = g((iO >> 3) + 1, (iH >> 3) + 1, (iF >> 3) + 1);
            int[] iArr = this.a;
            iArr[iG] = iArr[iG] + iIntValue2;
            int[] iArr2 = this.b;
            iArr2[iG] = iArr2[iG] + (iO * iIntValue2);
            int[] iArr3 = this.c;
            iArr3[iG] = iArr3[iG] + (iH * iIntValue2);
            int[] iArr4 = this.d;
            iArr4[iG] = iArr4[iG] + (iF * iIntValue2);
            double[] dArr = this.e;
            dArr[iG] = dArr[iG] + (iIntValue2 * ((iO * iO) + (iH * iH) + (iF * iF)));
        }
    }

    public c c(int i) {
        int i2;
        this.f = new b[i];
        for (int i3 = 0; i3 < i; i3++) {
            this.f[i3] = new b(null);
        }
        double[] dArr = new double[i];
        b bVar = this.f[0];
        bVar.b = 32;
        bVar.d = 32;
        bVar.f = 32;
        int i4 = 0;
        int i5 = 1;
        while (true) {
            if (i5 >= i) {
                i2 = i;
                break;
            }
            b[] bVarArr = this.f;
            if (f(bVarArr[i4], bVarArr[i5]).booleanValue()) {
                b bVar2 = this.f[i4];
                dArr[i4] = bVar2.g > 1 ? k(bVar2) : 0.0d;
                b bVar3 = this.f[i5];
                dArr[i5] = bVar3.g > 1 ? k(bVar3) : 0.0d;
            } else {
                dArr[i4] = 0.0d;
                i5--;
            }
            double d2 = dArr[0];
            int i6 = 0;
            for (int i7 = 1; i7 <= i5; i7++) {
                double d3 = dArr[i7];
                if (d3 > d2) {
                    i6 = i7;
                    d2 = d3;
                }
            }
            if (d2 <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                i2 = i5 + 1;
                break;
            }
            i5++;
            i4 = i6;
        }
        return new c(i, i2);
    }

    public void d() {
        int i = 1;
        while (true) {
            int i2 = 33;
            if (i >= 33) {
                return;
            }
            int[] iArr = new int[33];
            int[] iArr2 = new int[33];
            int[] iArr3 = new int[33];
            int[] iArr4 = new int[33];
            double[] dArr = new double[33];
            int i3 = 1;
            while (i3 < i2) {
                int i4 = 0;
                int i5 = 0;
                double d2 = 0.0d;
                int i6 = 1;
                int i7 = 0;
                int i8 = 0;
                while (i6 < i2) {
                    int iG = g(i, i3, i6);
                    i4 += this.a[iG];
                    i7 += this.b[iG];
                    i8 += this.c[iG];
                    i5 += this.d[iG];
                    d2 += this.e[iG];
                    iArr[i6] = iArr[i6] + i4;
                    iArr2[i6] = iArr2[i6] + i7;
                    iArr3[i6] = iArr3[i6] + i8;
                    iArr4[i6] = iArr4[i6] + i5;
                    dArr[i6] = dArr[i6] + d2;
                    int iG2 = g(i - 1, i3, i6);
                    int i9 = i6;
                    int[] iArr5 = this.a;
                    iArr5[iG] = iArr5[iG2] + iArr[i9];
                    int[] iArr6 = this.b;
                    iArr6[iG] = iArr6[iG2] + iArr2[i9];
                    int[] iArr7 = this.c;
                    iArr7[iG] = iArr7[iG2] + iArr3[i9];
                    int[] iArr8 = this.d;
                    iArr8[iG] = iArr8[iG2] + iArr4[i9];
                    double[] dArr2 = this.e;
                    dArr2[iG] = dArr2[iG2] + dArr[i9];
                    i6 = i9 + 1;
                    i2 = 33;
                }
                i3++;
                i2 = 33;
            }
            i++;
        }
    }

    public List<Integer> e(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            b bVar = this.f[i2];
            int iL = l(bVar, this.a);
            if (iL > 0) {
                int iL2 = l(bVar, this.b) / iL;
                int iL3 = l(bVar, this.c) / iL;
                arrayList.add(Integer.valueOf(((l(bVar, this.d) / iL) & 255) | ((iL2 & 255) << 16) | ViewCompat.MEASURED_STATE_MASK | ((iL3 & 255) << 8)));
            }
        }
        return arrayList;
    }

    public Boolean f(b bVar, b bVar2) {
        int iL = l(bVar, this.b);
        int iL2 = l(bVar, this.c);
        int iL3 = l(bVar, this.d);
        int iL4 = l(bVar, this.a);
        Direction direction = Direction.RED;
        d dVarH = h(bVar, direction, bVar.a + 1, bVar.b, iL, iL2, iL3, iL4);
        Direction direction2 = Direction.GREEN;
        d dVarH2 = h(bVar, direction2, bVar.c + 1, bVar.d, iL, iL2, iL3, iL4);
        Direction direction3 = Direction.BLUE;
        d dVarH3 = h(bVar, direction3, bVar.e + 1, bVar.f, iL, iL2, iL3, iL4);
        double d2 = dVarH.b;
        double d3 = dVarH2.b;
        double d4 = dVarH3.b;
        if (d2 < d3 || d2 < d4) {
            if (d3 >= d2 && d3 >= d4) {
                direction3 = direction2;
            }
        } else {
            if (dVarH.a < 0) {
                return Boolean.FALSE;
            }
            direction3 = direction;
        }
        bVar2.b = bVar.b;
        bVar2.d = bVar.d;
        bVar2.f = bVar.f;
        int i = a.a[direction3.ordinal()];
        if (i == 1) {
            int i2 = dVarH.a;
            bVar.b = i2;
            bVar2.a = i2;
            bVar2.c = bVar.c;
            bVar2.e = bVar.e;
        } else if (i == 2) {
            int i3 = dVarH2.a;
            bVar.d = i3;
            bVar2.a = bVar.a;
            bVar2.c = i3;
            bVar2.e = bVar.e;
        } else if (i == 3) {
            int i4 = dVarH3.a;
            bVar.f = i4;
            bVar2.a = bVar.a;
            bVar2.c = bVar.c;
            bVar2.e = i4;
        }
        bVar.g = (bVar.b - bVar.a) * (bVar.d - bVar.c) * (bVar.f - bVar.e);
        bVar2.g = (bVar2.b - bVar2.a) * (bVar2.d - bVar2.c) * (bVar2.f - bVar2.e);
        return Boolean.TRUE;
    }

    public d h(b bVar, Direction direction, int i, int i2, int i3, int i4, int i5, int i6) {
        QuantizerWu quantizerWu = this;
        b bVar2 = bVar;
        int iA = a(bVar2, direction, quantizerWu.b);
        int iA2 = a(bVar2, direction, quantizerWu.c);
        int iA3 = a(bVar2, direction, quantizerWu.d);
        int iA4 = a(bVar2, direction, quantizerWu.a);
        int i7 = -1;
        double d2 = 0.0d;
        int i8 = i;
        while (i8 < i2) {
            int iJ = j(bVar2, direction, i8, quantizerWu.b) + iA;
            int iJ2 = j(bVar2, direction, i8, quantizerWu.c) + iA2;
            int iJ3 = j(bVar2, direction, i8, quantizerWu.d) + iA3;
            int iJ4 = j(bVar2, direction, i8, quantizerWu.a) + iA4;
            if (iJ4 != 0) {
                double d3 = (((iJ * iJ) + (iJ2 * iJ2)) + (iJ3 * iJ3)) / iJ4;
                int i9 = i3 - iJ;
                int i10 = i4 - iJ2;
                int i11 = i5 - iJ3;
                int i12 = i6 - iJ4;
                if (i12 != 0) {
                    double d4 = d3 + ((((i9 * i9) + (i10 * i10)) + (i11 * i11)) / i12);
                    if (d4 > d2) {
                        d2 = d4;
                        i7 = i8;
                    }
                }
            }
            i8++;
            quantizerWu = this;
            bVar2 = bVar;
        }
        return new d(i7, d2);
    }

    public f5f i(int[] iArr, int i) {
        b(new e5f().a(iArr, i).a);
        d();
        List<Integer> listE = e(c(i).a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Integer num : listE) {
            num.intValue();
            linkedHashMap.put(num, 0);
        }
        return new f5f(linkedHashMap);
    }

    public double k(b bVar) {
        int iL = l(bVar, this.b);
        int iL2 = l(bVar, this.c);
        int iL3 = l(bVar, this.d);
        return (((((((this.e[g(bVar.b, bVar.d, bVar.f)] - this.e[g(bVar.b, bVar.d, bVar.e)]) - this.e[g(bVar.b, bVar.c, bVar.f)]) + this.e[g(bVar.b, bVar.c, bVar.e)]) - this.e[g(bVar.a, bVar.d, bVar.f)]) + this.e[g(bVar.a, bVar.d, bVar.e)]) + this.e[g(bVar.a, bVar.c, bVar.f)]) - this.e[g(bVar.a, bVar.c, bVar.e)]) - ((((iL * iL) + (iL2 * iL2)) + (iL3 * iL3)) / l(bVar, this.a));
    }

    public static final class b {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;

        public b() {
            this.a = 0;
            this.b = 0;
            this.c = 0;
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }
}
