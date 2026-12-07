package com.google.zxing.pdf417.decoder;

import com.google.zxing.FormatException;
import com.oplus.aiunit.vision.hp6;
import com.oplus.aiunit.vision.o85;
import com.oplus.aiunit.vision.t1e;
import java.math.BigInteger;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class DecodedBitStreamParser {
    public static final char[] a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();
    public static final char[] b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();
    public static final BigInteger[] c;

    public enum Mode {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Mode.values().length];
            a = iArr;
            try {
                iArr[Mode.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Mode.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Mode.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Mode.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Mode.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Mode.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = c;
            if (i >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i] = bigIntegerArr2[i - 1].multiply(bigIntegerValueOf);
            i++;
        }
    }

    public static int a(int i, int[] iArr, int i2, hp6 hp6Var) throws FormatException {
        int i3;
        int i4;
        boolean z = false;
        while (i2 < iArr[0] && !z) {
            while (true) {
                i3 = iArr[0];
                if (i2 >= i3 || iArr[i2] != 927) {
                    break;
                }
                hp6Var.f(iArr[i2 + 1]);
                i2 += 2;
            }
            if (i2 >= i3 || iArr[i2] >= 900) {
                z = true;
            } else {
                long j = 0;
                int i5 = 0;
                while (true) {
                    i4 = i2 + 1;
                    j = (j * 900) + iArr[i2];
                    i5++;
                    if (i5 >= 5 || i4 >= iArr[0] || iArr[i4] >= 900) {
                        break;
                    }
                    i2 = i4;
                }
                if (i5 != 5 || (i != 924 && (i4 >= iArr[0] || iArr[i4] >= 900))) {
                    i4 -= i5;
                    while (i4 < iArr[0] && !z) {
                        int i6 = i4 + 1;
                        int i7 = iArr[i4];
                        if (i7 < 900) {
                            hp6Var.a((byte) i7);
                            i4 = i6;
                        } else if (i7 == 927) {
                            i4 += 2;
                            hp6Var.f(iArr[i6]);
                        } else {
                            z = true;
                        }
                    }
                } else {
                    for (int i8 = 0; i8 < 6; i8++) {
                        hp6Var.a((byte) (j >> ((5 - i8) * 8)));
                    }
                }
                i2 = i4;
            }
        }
        return i2;
    }

    public static o85 b(int[] iArr, String str) throws FormatException {
        hp6 hp6Var = new hp6(iArr.length * 2);
        int iG = g(iArr, 1, hp6Var);
        t1e t1eVar = new t1e();
        while (iG < iArr[0]) {
            int i = iG + 1;
            int i2 = iArr[iG];
            if (i2 != 913) {
                switch (i2) {
                    case 900:
                        iG = g(iArr, i, hp6Var);
                        continue;
                    case 901:
                        break;
                    case 902:
                        iG = f(iArr, i, hp6Var);
                        continue;
                    default:
                        switch (i2) {
                            case 922:
                            case 923:
                                throw FormatException.getFormatInstance();
                            case 924:
                                break;
                            case 925:
                                iG += 2;
                                continue;
                            case 926:
                                iG += 3;
                                continue;
                            case 927:
                                iG += 2;
                                hp6Var.f(iArr[i]);
                                continue;
                            case 928:
                                iG = d(iArr, i, t1eVar);
                                continue;
                            default:
                                iG = g(iArr, iG, hp6Var);
                                continue;
                        }
                }
                iG = a(i2, iArr, i, hp6Var);
            } else {
                iG += 2;
                hp6Var.b((char) iArr[i]);
            }
        }
        if (hp6Var.h() && t1eVar.a() == null) {
            throw FormatException.getFormatInstance();
        }
        o85 o85Var = new o85(null, hp6Var.toString(), null, str);
        o85Var.p(t1eVar);
        return o85Var;
    }

    public static String c(int[] iArr, int i) throws FormatException {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i2 = 0; i2 < i; i2++) {
            bigIntegerAdd = bigIntegerAdd.add(c[(i - i2) - 1].multiply(BigInteger.valueOf(iArr[i2])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw FormatException.getFormatInstance();
    }

    public static int d(int[] iArr, int i, t1e t1eVar) throws FormatException {
        int i2;
        if (i + 2 > iArr[0]) {
            throw FormatException.getFormatInstance();
        }
        int[] iArr2 = new int[2];
        int i3 = 0;
        while (i3 < 2) {
            iArr2[i3] = iArr[i];
            i3++;
            i++;
        }
        String strC = c(iArr2, 2);
        if (strC.isEmpty()) {
            t1eVar.k(0);
        } else {
            try {
                t1eVar.k(Integer.parseInt(strC));
            } catch (NumberFormatException unused) {
                throw FormatException.getFormatInstance();
            }
        }
        StringBuilder sb = new StringBuilder();
        while (i < iArr[0] && i < iArr.length && (i2 = iArr[i]) != 922 && i2 != 923) {
            sb.append(String.format("%03d", Integer.valueOf(i2)));
            i++;
        }
        if (sb.length() == 0) {
            throw FormatException.getFormatInstance();
        }
        t1eVar.e(sb.toString());
        int i4 = iArr[i] == 923 ? i + 1 : -1;
        while (i < iArr[0]) {
            int i5 = iArr[i];
            if (i5 == 922) {
                i++;
                t1eVar.h(true);
            } else {
                if (i5 != 923) {
                    throw FormatException.getFormatInstance();
                }
                switch (iArr[i + 1]) {
                    case 0:
                        hp6 hp6Var = new hp6();
                        i = g(iArr, i + 2, hp6Var);
                        t1eVar.f(hp6Var.toString());
                        break;
                    case 1:
                        hp6 hp6Var2 = new hp6();
                        i = f(iArr, i + 2, hp6Var2);
                        try {
                            t1eVar.j(Integer.parseInt(hp6Var2.toString()));
                            break;
                        } catch (NumberFormatException unused2) {
                            throw FormatException.getFormatInstance();
                        }
                    case 2:
                        hp6 hp6Var3 = new hp6();
                        i = f(iArr, i + 2, hp6Var3);
                        try {
                            t1eVar.m(Long.parseLong(hp6Var3.toString()));
                            break;
                        } catch (NumberFormatException unused3) {
                            throw FormatException.getFormatInstance();
                        }
                    case 3:
                        hp6 hp6Var4 = new hp6();
                        i = g(iArr, i + 2, hp6Var4);
                        t1eVar.l(hp6Var4.toString());
                        break;
                    case 4:
                        hp6 hp6Var5 = new hp6();
                        i = g(iArr, i + 2, hp6Var5);
                        t1eVar.c(hp6Var5.toString());
                        break;
                    case 5:
                        hp6 hp6Var6 = new hp6();
                        i = f(iArr, i + 2, hp6Var6);
                        try {
                            t1eVar.g(Long.parseLong(hp6Var6.toString()));
                            break;
                        } catch (NumberFormatException unused4) {
                            throw FormatException.getFormatInstance();
                        }
                    case 6:
                        hp6 hp6Var7 = new hp6();
                        i = f(iArr, i + 2, hp6Var7);
                        try {
                            t1eVar.d(Integer.parseInt(hp6Var7.toString()));
                            break;
                        } catch (NumberFormatException unused5) {
                            throw FormatException.getFormatInstance();
                        }
                    default:
                        throw FormatException.getFormatInstance();
                }
            }
        }
        if (i4 != -1) {
            int i6 = i - i4;
            if (t1eVar.b()) {
                i6--;
            }
            if (i6 > 0) {
                t1eVar.i(Arrays.copyOfRange(iArr, i4, i6 + i4));
            }
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[FALL_THROUGH, PHI: r3 r4
  0x0052: PHI (r3v10 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode) = 
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v2 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v3 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v5 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v12 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
 binds: [B:70:0x00dd, B:65:0x00cc, B:67:0x00d0, B:59:0x00b9, B:53:0x00a9, B:56:0x00af, B:46:0x0095, B:40:0x0083, B:42:0x0087, B:23:0x0050] A[DONT_GENERATE, DONT_INLINE]
  0x0052: PHI (r4v13 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode) = 
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v3 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v6 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v9 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
 binds: [B:70:0x00dd, B:65:0x00cc, B:67:0x00d0, B:59:0x00b9, B:53:0x00a9, B:56:0x00af, B:46:0x0095, B:40:0x0083, B:42:0x0087, B:23:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Mode e(int[] iArr, int[] iArr2, int i, hp6 hp6Var, Mode mode) {
        int i2;
        char c2;
        Mode mode2;
        char c3;
        Mode mode3;
        Mode mode4 = mode;
        Mode mode5 = mode4;
        Mode mode6 = mode5;
        int i3 = 0;
        while (i3 < i) {
            int i4 = iArr[i3];
            char c4 = ' ';
            switch (a.a[mode5.ordinal()]) {
                case 1:
                    if (i4 < 26) {
                        i2 = i4 + 65;
                        c2 = (char) i2;
                        Mode mode7 = mode6;
                        mode6 = mode5;
                        c3 = c2;
                        mode3 = mode7;
                        break;
                    } else {
                        if (i4 != 900) {
                            if (i4 != 913) {
                                switch (i4) {
                                    case 26:
                                        break;
                                    case 27:
                                        mode4 = Mode.LOWER;
                                        break;
                                    case 28:
                                        mode4 = Mode.MIXED;
                                        break;
                                    case 29:
                                        mode6 = mode5;
                                        mode5 = Mode.PUNCT_SHIFT;
                                    default:
                                        c4 = 0;
                                        break;
                                }
                                mode3 = mode6;
                                mode6 = mode5;
                                c3 = c4;
                                break;
                            } else {
                                hp6Var.b((char) iArr2[i3]);
                            }
                            c4 = 0;
                            mode3 = mode6;
                            mode6 = mode5;
                            c3 = c4;
                        } else {
                            mode4 = Mode.ALPHA;
                        }
                        c4 = 0;
                        mode5 = mode4;
                        mode3 = mode6;
                        mode6 = mode5;
                        c3 = c4;
                    }
                case 2:
                    if (i4 < 26) {
                        i2 = i4 + 97;
                        c2 = (char) i2;
                        Mode mode72 = mode6;
                        mode6 = mode5;
                        c3 = c2;
                        mode3 = mode72;
                        break;
                    } else {
                        if (i4 != 900) {
                            if (i4 != 913) {
                                switch (i4) {
                                    case 27:
                                        mode2 = Mode.ALPHA_SHIFT;
                                        Mode mode8 = mode2;
                                        mode6 = mode5;
                                        mode5 = mode8;
                                    case 28:
                                        mode4 = Mode.MIXED;
                                        break;
                                    case 29:
                                        mode2 = Mode.PUNCT_SHIFT;
                                        Mode mode82 = mode2;
                                        mode6 = mode5;
                                        mode5 = mode82;
                                }
                                mode3 = mode6;
                                mode6 = mode5;
                                c3 = c4;
                                break;
                            } else {
                                hp6Var.b((char) iArr2[i3]);
                            }
                            c4 = 0;
                            mode3 = mode6;
                            mode6 = mode5;
                            c3 = c4;
                        } else {
                            mode4 = Mode.ALPHA;
                        }
                        c4 = 0;
                        mode5 = mode4;
                        mode3 = mode6;
                        mode6 = mode5;
                        c3 = c4;
                    }
                case 3:
                    if (i4 < 25) {
                        c2 = b[i4];
                        Mode mode722 = mode6;
                        mode6 = mode5;
                        c3 = c2;
                        mode3 = mode722;
                        break;
                    } else if (i4 == 900) {
                        mode4 = Mode.ALPHA;
                        c4 = 0;
                        mode5 = mode4;
                        mode3 = mode6;
                        mode6 = mode5;
                        c3 = c4;
                        break;
                    } else {
                        if (i4 != 913) {
                            switch (i4) {
                                case 25:
                                    mode4 = Mode.PUNCT;
                                    c4 = 0;
                                    mode5 = mode4;
                                    break;
                                case 27:
                                    mode4 = Mode.LOWER;
                                    c4 = 0;
                                    mode5 = mode4;
                                    break;
                                case 29:
                                    mode6 = mode5;
                                    mode5 = Mode.PUNCT_SHIFT;
                            }
                            mode3 = mode6;
                            mode6 = mode5;
                            c3 = c4;
                        } else {
                            hp6Var.b((char) iArr2[i3]);
                        }
                        c4 = 0;
                        mode3 = mode6;
                        mode6 = mode5;
                        c3 = c4;
                    }
                case 4:
                    if (i4 >= 29) {
                        if (i4 == 29 || i4 == 900) {
                            mode4 = Mode.ALPHA;
                            mode5 = mode4;
                        } else if (i4 == 913) {
                            hp6Var.b((char) iArr2[i3]);
                        }
                        mode3 = mode6;
                        mode6 = mode5;
                        c3 = 0;
                        break;
                    } else {
                        c2 = a[i4];
                        Mode mode7222 = mode6;
                        mode6 = mode5;
                        c3 = c2;
                        mode3 = mode7222;
                        break;
                    }
                case 5:
                    if (i4 < 26) {
                        c3 = (char) (i4 + 65);
                        mode3 = mode6;
                        break;
                    } else {
                        if (i4 != 26) {
                            if (i4 == 900) {
                                mode5 = Mode.ALPHA;
                                c4 = 0;
                                mode3 = mode6;
                                mode6 = mode5;
                                c3 = c4;
                                break;
                            } else {
                                c4 = 0;
                            }
                        }
                        mode5 = mode6;
                        mode3 = mode6;
                        mode6 = mode5;
                        c3 = c4;
                    }
                case 6:
                    if (i4 < 29) {
                        c3 = a[i4];
                    } else if (i4 == 29 || i4 == 900) {
                        mode5 = Mode.ALPHA;
                        mode3 = mode6;
                        mode6 = mode5;
                        c3 = 0;
                        break;
                    } else {
                        if (i4 == 913) {
                            hp6Var.b((char) iArr2[i3]);
                        }
                        c3 = 0;
                    }
                    mode3 = mode6;
                    break;
                default:
                    mode3 = mode6;
                    mode6 = mode5;
                    c3 = 0;
                    break;
            }
            if (c3 != 0) {
                hp6Var.b(c3);
            }
            i3++;
            mode5 = mode6;
            mode6 = mode3;
        }
        return mode4;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x003c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0007 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f(int[] iArr, int i, hp6 hp6Var) throws FormatException {
        int[] iArr2 = new int[15];
        boolean z = false;
        int i2 = 0;
        while (true) {
            int i3 = iArr[0];
            if (i < i3 && !z) {
                int i4 = i + 1;
                int i5 = iArr[i];
                if (i4 == i3) {
                    z = true;
                }
                if (i5 < 900) {
                    iArr2[i2] = i5;
                    i2++;
                } else {
                    if (i5 != 900 && i5 != 901 && i5 != 927 && i5 != 928) {
                        switch (i5) {
                        }
                        if (i2 % 15 == 0 || i5 == 902 || z) {
                            if (i2 > 0) {
                                hp6Var.d(c(iArr2, i2));
                                i2 = 0;
                            }
                        }
                    }
                    z = true;
                    if (i2 % 15 == 0) {
                    }
                    if (i2 > 0) {
                    }
                }
                i = i4;
                if (i2 % 15 == 0) {
                }
                if (i2 > 0) {
                }
            }
        }
        return i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x003a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x003d. Please report as an issue. */
    public static int g(int[] iArr, int i, hp6 hp6Var) throws FormatException {
        int i2 = iArr[0];
        int[] iArr2 = new int[(i2 - i) * 2];
        int[] iArr3 = new int[(i2 - i) * 2];
        Mode mode = Mode.ALPHA;
        boolean z = false;
        int i3 = 0;
        while (i < iArr[0] && !z) {
            int i4 = i + 1;
            int i5 = iArr[i];
            if (i5 < 900) {
                iArr2[i3] = i5 / 30;
                iArr2[i3 + 1] = i5 % 30;
                i3 += 2;
            } else if (i5 == 913) {
                iArr2[i3] = 913;
                i += 2;
                iArr3[i3] = iArr[i4];
                i3++;
            } else if (i5 != 927) {
                if (i5 != 928) {
                    switch (i5) {
                        case 900:
                            iArr2[i3] = 900;
                            i3++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i5) {
                            }
                    }
                }
                z = true;
            } else {
                Mode modeE = e(iArr2, iArr3, i3, hp6Var, mode);
                i += 2;
                hp6Var.f(iArr[i4]);
                int i6 = iArr[0];
                if (i > i6) {
                    throw FormatException.getFormatInstance();
                }
                mode = modeE;
                iArr3 = new int[(i6 - i) * 2];
                iArr2 = new int[(i6 - i) * 2];
                i3 = 0;
            }
            i = i4;
        }
        e(iArr2, iArr3, i3, hp6Var, mode);
        return i;
    }
}
