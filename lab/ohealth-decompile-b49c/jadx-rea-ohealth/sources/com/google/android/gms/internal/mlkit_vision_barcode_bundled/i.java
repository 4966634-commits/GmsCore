package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.dnr;
import com.oplus.aiunit.vision.eqr;
import com.oplus.aiunit.vision.g9r;
import com.oplus.aiunit.vision.h3r;
import com.oplus.aiunit.vision.hbr;
import com.oplus.aiunit.vision.odr;
import com.oplus.aiunit.vision.pdr;
import com.oplus.aiunit.vision.xbr;
import com.oplus.aiunit.vision.y6r;
import com.oplus.aiunit.vision.ypr;
import com.oplus.aiunit.vision.zjr;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class i {
    public static volatile int a = 100;

    public static int a(byte[] bArr, int i, h3r h3rVar) throws zzer {
        int iJ = j(bArr, i, h3rVar);
        int i2 = h3rVar.a;
        if (i2 < 0) {
            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - iJ) {
            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            h3rVar.c = zzdf.zzb;
            return iJ;
        }
        h3rVar.c = zzdf.zzr(bArr, iJ, i2);
        return iJ + i2;
    }

    public static int b(int i, byte[] bArr, int i2, int i3, n nVar, hbr hbrVar, ypr yprVar, h3r h3rVar) throws IOException {
        g9r g9rVar = nVar.zzb;
        zzhf zzhfVar = hbrVar.b.j;
        Object objValueOf = null;
        if (zzhfVar == zzhf.zzn) {
            j(bArr, i2, h3rVar);
            throw null;
        }
        switch (zzhfVar.ordinal()) {
            case 0:
                i2 += 8;
                objValueOf = Double.valueOf(Double.longBitsToDouble(q(bArr, i2)));
                break;
            case 1:
                i2 += 4;
                objValueOf = Float.valueOf(Float.intBitsToFloat(c(bArr, i2)));
                break;
            case 2:
            case 3:
                i2 = m(bArr, i2, h3rVar);
                objValueOf = Long.valueOf(h3rVar.b);
                break;
            case 4:
            case 12:
                i2 = j(bArr, i2, h3rVar);
                objValueOf = Integer.valueOf(h3rVar.a);
                break;
            case 5:
            case 15:
                i2 += 8;
                objValueOf = Long.valueOf(q(bArr, i2));
                break;
            case 6:
            case 14:
                i2 += 4;
                objValueOf = Integer.valueOf(c(bArr, i2));
                break;
            case 7:
                i2 = m(bArr, i2, h3rVar);
                objValueOf = Boolean.valueOf(h3rVar.b != 0);
                break;
            case 8:
                i2 = h(bArr, i2, h3rVar);
                objValueOf = h3rVar.c;
                break;
            case 9:
                int i4 = ((i >>> 3) << 3) | 4;
                dnr dnrVarB = zjr.a().b(hbrVar.a.getClass());
                Object objE = g9rVar.e(hbrVar.b);
                if (objE == null) {
                    objE = dnrVarB.zze();
                    g9rVar.i(hbrVar.b, objE);
                }
                return n(objE, dnrVarB, bArr, i2, i3, i4, h3rVar);
            case 10:
                dnr dnrVarB2 = zjr.a().b(hbrVar.a.getClass());
                Object objE2 = g9rVar.e(hbrVar.b);
                if (objE2 == null) {
                    objE2 = dnrVarB2.zze();
                    g9rVar.i(hbrVar.b, objE2);
                }
                return o(objE2, dnrVarB2, bArr, i2, i3, h3rVar);
            case 11:
                i2 = a(bArr, i2, h3rVar);
                objValueOf = h3rVar.c;
                break;
            case 13:
                throw new IllegalStateException("Shouldn't reach here.");
            case 16:
                i2 = j(bArr, i2, h3rVar);
                objValueOf = Integer.valueOf(y6r.a(h3rVar.a));
                break;
            case 17:
                i2 = m(bArr, i2, h3rVar);
                objValueOf = Long.valueOf(y6r.b(h3rVar.b));
                break;
        }
        g9rVar.i(hbrVar.b, objValueOf);
        return i2;
    }

    public static int c(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int d(dnr dnrVar, byte[] bArr, int i, int i2, int i3, h3r h3rVar) throws IOException {
        Object objZze = dnrVar.zze();
        int iN = n(objZze, dnrVar, bArr, i, i2, i3, h3rVar);
        dnrVar.a(objZze);
        h3rVar.c = objZze;
        return iN;
    }

    public static int e(dnr dnrVar, byte[] bArr, int i, int i2, h3r h3rVar) throws IOException {
        Object objZze = dnrVar.zze();
        int iO = o(objZze, dnrVar, bArr, i, i2, h3rVar);
        dnrVar.a(objZze);
        h3rVar.c = objZze;
        return iO;
    }

    public static int f(dnr dnrVar, int i, byte[] bArr, int i2, int i3, odr odrVar, h3r h3rVar) throws IOException {
        int iE = e(dnrVar, bArr, i2, i3, h3rVar);
        odrVar.add(h3rVar.c);
        while (iE < i3) {
            int iJ = j(bArr, iE, h3rVar);
            if (i != h3rVar.a) {
                break;
            }
            iE = e(dnrVar, bArr, iJ, i3, h3rVar);
            odrVar.add(h3rVar.c);
        }
        return iE;
    }

    public static int g(byte[] bArr, int i, odr odrVar, h3r h3rVar) throws IOException {
        xbr xbrVar = (xbr) odrVar;
        int iJ = j(bArr, i, h3rVar);
        int i2 = h3rVar.a + iJ;
        while (iJ < i2) {
            iJ = j(bArr, iJ, h3rVar);
            xbrVar.zzg(h3rVar.a);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int h(byte[] bArr, int i, h3r h3rVar) throws zzer {
        int iJ = j(bArr, i, h3rVar);
        int i2 = h3rVar.a;
        if (i2 < 0) {
            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 == 0) {
            h3rVar.c = "";
            return iJ;
        }
        h3rVar.c = new String(bArr, iJ, i2, pdr.a);
        return iJ + i2;
    }

    public static int i(int i, byte[] bArr, int i2, int i3, eqr eqrVar, h3r h3rVar) throws zzer {
        if ((i >>> 3) == 0) {
            throw new zzer("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM = m(bArr, i2, h3rVar);
            eqrVar.j(i, Long.valueOf(h3rVar.b));
            return iM;
        }
        if (i4 == 1) {
            eqrVar.j(i, Long.valueOf(q(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iJ = j(bArr, i2, h3rVar);
            int i5 = h3rVar.a;
            if (i5 < 0) {
                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 > bArr.length - iJ) {
                throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                eqrVar.j(i, zzdf.zzb);
            } else {
                eqrVar.j(i, zzdf.zzr(bArr, iJ, i5));
            }
            return iJ + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzer("Protocol message contained an invalid tag (zero).");
            }
            eqrVar.j(i, Integer.valueOf(c(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        eqr eqrVarF = eqr.f();
        int i7 = h3rVar.e + 1;
        h3rVar.e = i7;
        r(i7);
        int i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iJ2 = j(bArr, i2, h3rVar);
            int i9 = h3rVar.a;
            if (i9 == i6) {
                i8 = i9;
                i2 = iJ2;
                break;
            }
            i2 = i(i9, bArr, iJ2, i3, eqrVarF, h3rVar);
            i8 = i9;
        }
        h3rVar.e--;
        if (i2 > i3 || i8 != i6) {
            throw new zzer("Failed to parse the message.");
        }
        eqrVar.j(i, eqrVarF);
        return i2;
    }

    public static int j(byte[] bArr, int i, h3r h3rVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return k(b, bArr, i2, h3rVar);
        }
        h3rVar.a = b;
        return i2;
    }

    public static int k(int i, byte[] bArr, int i2, h3r h3rVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            h3rVar.a = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            h3rVar.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            h3rVar.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            h3rVar.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                h3rVar.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int l(int i, byte[] bArr, int i2, int i3, odr odrVar, h3r h3rVar) {
        xbr xbrVar = (xbr) odrVar;
        int iJ = j(bArr, i2, h3rVar);
        xbrVar.zzg(h3rVar.a);
        while (iJ < i3) {
            int iJ2 = j(bArr, iJ, h3rVar);
            if (i != h3rVar.a) {
                break;
            }
            iJ = j(bArr, iJ2, h3rVar);
            xbrVar.zzg(h3rVar.a);
        }
        return iJ;
    }

    public static int m(byte[] bArr, int i, h3r h3rVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            h3rVar.b = j;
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
        h3rVar.b = j2;
        return i3;
    }

    public static int n(Object obj, dnr dnrVar, byte[] bArr, int i, int i2, int i3, h3r h3rVar) throws IOException {
        int i4 = h3rVar.e + 1;
        h3rVar.e = i4;
        r(i4);
        int iU = ((s) dnrVar).u(obj, bArr, i, i2, i3, h3rVar);
        h3rVar.e--;
        h3rVar.c = obj;
        return iU;
    }

    public static int o(Object obj, dnr dnrVar, byte[] bArr, int i, int i2, h3r h3rVar) throws IOException {
        int iK = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iK = k(i3, bArr, iK, h3rVar);
            i3 = h3rVar.a;
        }
        int i4 = iK;
        if (i3 < 0 || i3 > i2 - i4) {
            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i5 = h3rVar.e + 1;
        h3rVar.e = i5;
        r(i5);
        int i6 = i4 + i3;
        dnrVar.b(obj, bArr, i4, i6, h3rVar);
        h3rVar.e--;
        h3rVar.c = obj;
        return i6;
    }

    public static int p(int i, byte[] bArr, int i2, int i3, h3r h3rVar) throws zzer {
        if ((i >>> 3) == 0) {
            throw new zzer("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return m(bArr, i2, h3rVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return j(bArr, i2, h3rVar) + h3rVar.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new zzer("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = j(bArr, i2, h3rVar);
            i6 = h3rVar.a;
            if (i6 == i5) {
                break;
            }
            i2 = p(i6, bArr, i2, i3, h3rVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw new zzer("Failed to parse the message.");
        }
        return i2;
    }

    public static long q(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static void r(int i) throws zzer {
        if (i >= a) {
            throw new zzer("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
