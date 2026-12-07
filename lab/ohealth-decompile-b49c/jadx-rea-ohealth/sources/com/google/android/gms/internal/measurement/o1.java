package com.google.android.gms.internal.measurement;

import com.oplus.aiunit.vision.bis;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gwr;
import com.oplus.aiunit.vision.j4s;
import com.oplus.aiunit.vision.yds;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class o1 {
    public static double a(byte[] bArr, int i) {
        return Double.longBitsToDouble(r(bArr, i));
    }

    public static int b(int i, byte[] bArr, int i2, int i3, gwr gwrVar) throws zzjt {
        if ((i >>> 3) == 0) {
            throw zzjt.zzc();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return q(bArr, i2, gwrVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return p(bArr, i2, gwrVar) + gwrVar.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw zzjt.zzc();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = p(bArr, i2, gwrVar);
            i6 = gwrVar.a;
            if (i6 == i5) {
                break;
            }
            i2 = b(i6, bArr, i2, i3, gwrVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw zzjt.zzg();
        }
        return i2;
    }

    public static int c(int i, byte[] bArr, int i2, int i3, e5s<?> e5sVar, gwr gwrVar) {
        j4s j4sVar = (j4s) e5sVar;
        int iP = p(bArr, i2, gwrVar);
        j4sVar.c(gwrVar.a);
        while (iP < i3) {
            int iP2 = p(bArr, iP, gwrVar);
            if (i != gwrVar.a) {
                break;
            }
            iP = p(bArr, iP2, gwrVar);
            j4sVar.c(gwrVar.a);
        }
        return iP;
    }

    public static int d(int i, byte[] bArr, int i2, int i3, bis bisVar, gwr gwrVar) throws zzjt {
        if ((i >>> 3) == 0) {
            throw zzjt.zzc();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iQ = q(bArr, i2, gwrVar);
            bisVar.e(i, Long.valueOf(gwrVar.b));
            return iQ;
        }
        if (i4 == 1) {
            bisVar.e(i, Long.valueOf(r(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iP = p(bArr, i2, gwrVar);
            int i5 = gwrVar.a;
            if (i5 < 0) {
                throw zzjt.zzf();
            }
            if (i5 > bArr.length - iP) {
                throw zzjt.zzh();
            }
            if (i5 == 0) {
                bisVar.e(i, zzhx.zza);
            } else {
                bisVar.e(i, zzhx.zza(bArr, iP, i5));
            }
            return iP + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzjt.zzc();
            }
            bisVar.e(i, Integer.valueOf(o(bArr, i2)));
            return i2 + 4;
        }
        bis bisVarL = bis.l();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iP2 = p(bArr, i2, gwrVar);
            i7 = gwrVar.a;
            if (i7 == i6) {
                i2 = iP2;
                break;
            }
            i2 = d(i7, bArr, iP2, i3, bisVarL, gwrVar);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzjt.zzg();
        }
        bisVar.e(i, bisVarL);
        return i2;
    }

    public static int e(int i, byte[] bArr, int i2, gwr gwrVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            gwrVar.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            gwrVar.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            gwrVar.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            gwrVar.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                gwrVar.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int f(yds<?> ydsVar, int i, byte[] bArr, int i2, int i3, e5s<?> e5sVar, gwr gwrVar) throws IOException {
        int iH = h(ydsVar, bArr, i2, i3, gwrVar);
        e5sVar.add(gwrVar.c);
        while (iH < i3) {
            int iP = p(bArr, iH, gwrVar);
            if (i != gwrVar.a) {
                break;
            }
            iH = h(ydsVar, bArr, iP, i3, gwrVar);
            e5sVar.add(gwrVar.c);
        }
        return iH;
    }

    public static int g(yds ydsVar, byte[] bArr, int i, int i2, int i3, gwr gwrVar) throws IOException {
        Object objZza = ydsVar.zza();
        int i4 = i(objZza, ydsVar, bArr, i, i2, i3, gwrVar);
        ydsVar.zzc(objZza);
        gwrVar.c = objZza;
        return i4;
    }

    public static int h(yds ydsVar, byte[] bArr, int i, int i2, gwr gwrVar) throws IOException {
        Object objZza = ydsVar.zza();
        int iJ = j(objZza, ydsVar, bArr, i, i2, gwrVar);
        ydsVar.zzc(objZza);
        gwrVar.c = objZza;
        return iJ;
    }

    public static int i(Object obj, yds ydsVar, byte[] bArr, int i, int i2, int i3, gwr gwrVar) throws IOException {
        int iH = ((v1) ydsVar).h(obj, bArr, i, i2, i3, gwrVar);
        gwrVar.c = obj;
        return iH;
    }

    public static int j(Object obj, yds ydsVar, byte[] bArr, int i, int i2, gwr gwrVar) throws IOException {
        int iE = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iE = e(i3, bArr, iE, gwrVar);
            i3 = gwrVar.a;
        }
        int i4 = iE;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzjt.zzh();
        }
        int i5 = i4 + i3;
        ydsVar.d(obj, bArr, i4, i5, gwrVar);
        gwrVar.c = obj;
        return i5;
    }

    public static int k(byte[] bArr, int i, gwr gwrVar) throws zzjt {
        int iP = p(bArr, i, gwrVar);
        int i2 = gwrVar.a;
        if (i2 < 0) {
            throw zzjt.zzf();
        }
        if (i2 > bArr.length - iP) {
            throw zzjt.zzh();
        }
        if (i2 == 0) {
            gwrVar.c = zzhx.zza;
            return iP;
        }
        gwrVar.c = zzhx.zza(bArr, iP, i2);
        return iP + i2;
    }

    public static int l(byte[] bArr, int i, e5s<?> e5sVar, gwr gwrVar) throws IOException {
        j4s j4sVar = (j4s) e5sVar;
        int iP = p(bArr, i, gwrVar);
        int i2 = gwrVar.a + iP;
        while (iP < i2) {
            iP = p(bArr, iP, gwrVar);
            j4sVar.c(gwrVar.a);
        }
        if (iP == i2) {
            return iP;
        }
        throw zzjt.zzh();
    }

    public static float m(byte[] bArr, int i) {
        return Float.intBitsToFloat(o(bArr, i));
    }

    public static int n(byte[] bArr, int i, gwr gwrVar) throws zzjt {
        int iP = p(bArr, i, gwrVar);
        int i2 = gwrVar.a;
        if (i2 < 0) {
            throw zzjt.zzf();
        }
        if (i2 == 0) {
            gwrVar.c = "";
            return iP;
        }
        gwrVar.c = z1.d(bArr, iP, i2);
        return iP + i2;
    }

    public static int o(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static int p(byte[] bArr, int i, gwr gwrVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return e(b, bArr, i2, gwrVar);
        }
        gwrVar.a = b;
        return i2;
    }

    public static int q(byte[] bArr, int i, gwr gwrVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            gwrVar.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & 127) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & 127) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        gwrVar.b = j2;
        return i3;
    }

    public static long r(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }
}
