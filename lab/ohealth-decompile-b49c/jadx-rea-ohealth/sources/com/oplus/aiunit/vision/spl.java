package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.threeten.bp.Year;

/* loaded from: classes12.dex */
public final class spl {
    public static final int[] a = {9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, Year.MAX_VALUE, Integer.MAX_VALUE};
    public static final char[] b = {'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
    public static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', 'z'};
    public static final byte[] e = {45, 50, 49, 52, 55, 52, 56, 51, 54, 52, 56};
    public static final byte[] f = {45, 57, 50, 50, 51, 51, 55, 50, 48, 51, 54, 56, 53, 52, 55, 55, 53, 56, 48, 56};

    public static void a(int i, int i2, int i3, byte[] bArr) {
        int i4;
        int i5 = i2 + i3;
        if (i < 0) {
            i = -i;
            i4 = 45;
        } else {
            i4 = 0;
        }
        while (i >= 65536) {
            int i6 = i / 100;
            int i7 = i - (((i6 << 6) + (i6 << 5)) + (i6 << 2));
            bArr[i5 - 1] = (byte) c[i7];
            i5 -= 2;
            bArr[i5] = (byte) b[i7];
            i = i6;
        }
        while (true) {
            int i8 = (52429 * i) >>> 19;
            int i9 = i5 - 1;
            bArr[i9] = (byte) d[i - ((i8 << 3) + (i8 << 1))];
            if (i8 == 0) {
                break;
            }
            i = i8;
            i5 = i9;
        }
        if (i4 != 0) {
            bArr[i5 - 2] = (byte) i4;
        }
    }

    public static void b(long j, int i, int i2, byte[] bArr) {
        int i3;
        int i4 = i + i2;
        if (j < 0) {
            j = -j;
            i3 = 45;
        } else {
            i3 = 0;
        }
        while (j > 2147483647L) {
            long j2 = j / 100;
            int i5 = (int) (j - (((j2 << 6) + (j2 << 5)) + (j2 << 2)));
            bArr[i4 - 1] = (byte) c[i5];
            i4 -= 2;
            bArr[i4] = (byte) b[i5];
            j = j2;
        }
        int i6 = (int) j;
        while (i6 >= 65536) {
            int i7 = i6 / 100;
            int i8 = i6 - (((i7 << 6) + (i7 << 5)) + (i7 << 2));
            bArr[i4 - 1] = (byte) c[i8];
            i4 -= 2;
            bArr[i4] = (byte) b[i8];
            i6 = i7;
        }
        while (true) {
            int i9 = (52429 * i6) >>> 19;
            int i10 = i4 - 1;
            bArr[i10] = (byte) d[i6 - ((i9 << 3) + (i9 << 1))];
            if (i9 == 0) {
                break;
            }
            i6 = i9;
            i4 = i10;
        }
        if (i3 != 0) {
            bArr[i4 - 2] = (byte) i3;
        }
    }

    public static int c(int i) {
        int i2 = 0;
        while (i > a[i2]) {
            i2++;
        }
        return i2 + 1;
    }

    public static int d(long j) {
        long j2 = 10;
        for (int i = 1; i < 19; i++) {
            if (j < j2) {
                return i;
            }
            j2 *= 10;
        }
        return 19;
    }

    public static tva e(CharSequence charSequence, wzp wzpVar, tva tvaVar) {
        if (charSequence.length() == 0) {
            return tvaVar;
        }
        int length = tvaVar.a.length;
        throw null;
    }

    public static tva f(double d2, wzp wzpVar, tva tvaVar) {
        return e(Double.toString(d2), wzpVar, tvaVar);
    }

    public static tva g(float f2, wzp wzpVar, tva tvaVar) {
        return e(Float.toString(f2), wzpVar, tvaVar);
    }

    public static tva h(int i, wzp wzpVar, tva tvaVar) {
        if (i != Integer.MIN_VALUE) {
            int iC = i < 0 ? c(-i) + 1 : c(i);
            int i2 = tvaVar.b;
            int i3 = i2 + iC;
            byte[] bArr = tvaVar.a;
            if (i3 > bArr.length) {
                throw null;
            }
            a(i, i2, iC, bArr);
            tvaVar.b += iC;
            throw null;
        }
        byte[] bArr2 = e;
        int length = bArr2.length;
        int i4 = tvaVar.b;
        int i5 = i4 + length;
        byte[] bArr3 = tvaVar.a;
        if (i5 > bArr3.length) {
            throw null;
        }
        System.arraycopy(bArr2, 0, bArr3, i4, length);
        tvaVar.b += length;
        throw null;
    }

    public static tva i(long j, wzp wzpVar, tva tvaVar) {
        if (j != Long.MIN_VALUE) {
            int iD = j < 0 ? d(-j) + 1 : d(j);
            int i = tvaVar.b;
            int i2 = i + iD;
            byte[] bArr = tvaVar.a;
            if (i2 > bArr.length) {
                throw null;
            }
            b(j, i, iD, bArr);
            tvaVar.b += iD;
            throw null;
        }
        byte[] bArr2 = f;
        int length = bArr2.length;
        int i3 = tvaVar.b;
        int i4 = i3 + length;
        byte[] bArr3 = tvaVar.a;
        if (i4 > bArr3.length) {
            throw null;
        }
        System.arraycopy(bArr2, 0, bArr3, i3, length);
        tvaVar.b += length;
        throw null;
    }

    public static tva j(CharSequence charSequence, int i, int i2, wzp wzpVar, tva tvaVar) {
        byte[] bArr = tvaVar.a;
        int i3 = tvaVar.b;
        int i4 = i3 + i2;
        while (true) {
            char c2 = 0;
            while (true) {
                if (i == i2) {
                    break;
                }
                int i5 = i + 1;
                char cCharAt = charSequence.charAt(i);
                if (cCharAt >= 128) {
                    c2 = cCharAt;
                    i = i5;
                    break;
                }
                bArr[i3] = (byte) cCharAt;
                c2 = cCharAt;
                i = i5;
                i3++;
            }
            if (i == i2 && c2 < 128) {
                throw null;
            }
            if (c2 < 2048) {
                i4++;
                if (i4 > bArr.length) {
                    throw null;
                }
                int i6 = i3 + 1;
                bArr[i3] = (byte) (((c2 >> 6) & 31) | 192);
                i3 += 2;
                bArr[i6] = (byte) ((c2 & '?') | 128);
            } else {
                char c3 = c2;
                if (Character.isHighSurrogate(c3) && i < i2 && Character.isLowSurrogate(charSequence.charAt(i))) {
                    i4 += 3;
                    if (i4 > bArr.length) {
                        throw null;
                    }
                    int codePoint = Character.toCodePoint(c3, charSequence.charAt(i));
                    bArr[i3] = (byte) (((codePoint >> 18) & 7) | 240);
                    bArr[i3 + 1] = (byte) (((codePoint >> 12) & 63) | 128);
                    int i7 = i3 + 3;
                    bArr[i3 + 2] = (byte) (((codePoint >> 6) & 63) | 128);
                    i3 += 4;
                    bArr[i7] = (byte) ((codePoint & 63) | 128);
                    i++;
                } else {
                    i4 += 2;
                    if (i4 > bArr.length) {
                        throw null;
                    }
                    bArr[i3] = (byte) (((c2 >> '\f') & 15) | 224);
                    int i8 = i3 + 2;
                    bArr[i3 + 1] = (byte) (((c2 >> 6) & 63) | 128);
                    i3 += 3;
                    bArr[i8] = (byte) ((c2 & '?') | 128);
                }
            }
        }
    }

    public static tva k(CharSequence charSequence, int i, int i2, byte[] bArr, int i3, int i4, wzp wzpVar, tva tvaVar) {
        while (true) {
            char c2 = 0;
            while (true) {
                if (i != i2 && i3 != i4) {
                    int i5 = i + 1;
                    char cCharAt = charSequence.charAt(i);
                    if (cCharAt >= 128) {
                        c2 = cCharAt;
                        i = i5;
                        break;
                    }
                    bArr[i3] = (byte) cCharAt;
                    c2 = cCharAt;
                    i = i5;
                    i3++;
                } else {
                    break;
                }
            }
            if (i == i2 && c2 < 128) {
                throw null;
            }
            if (i3 == i4) {
                throw null;
            }
            if (c2 < 2048) {
                if (i3 == i4) {
                    throw null;
                }
                int i6 = i3 + 1;
                bArr[i3] = (byte) (((c2 >> 6) & 31) | 192);
                if (i6 == i4) {
                    throw null;
                }
                i3 += 2;
                bArr[i6] = (byte) ((c2 & '?') | 128);
            } else if (Character.isHighSurrogate(c2) && i < i2 && Character.isLowSurrogate(charSequence.charAt(i))) {
                if (i3 == i4) {
                    throw null;
                }
                int codePoint = Character.toCodePoint(c2, charSequence.charAt(i));
                int i7 = i3 + 1;
                bArr[i3] = (byte) (((codePoint >> 18) & 7) | 240);
                if (i7 == i4) {
                    throw null;
                }
                int i8 = i3 + 2;
                bArr[i7] = (byte) (((codePoint >> 12) & 63) | 128);
                if (i8 == i4) {
                    throw null;
                }
                int i9 = i3 + 3;
                bArr[i8] = (byte) (((codePoint >> 6) & 63) | 128);
                if (i9 == i4) {
                    throw null;
                }
                i3 += 4;
                bArr[i9] = (byte) ((codePoint & 63) | 128);
                i++;
            } else {
                if (i3 == i4) {
                    throw null;
                }
                int i10 = i3 + 1;
                bArr[i3] = (byte) (((c2 >> '\f') & 15) | 224);
                if (i10 == i4) {
                    throw null;
                }
                int i11 = i3 + 2;
                bArr[i10] = (byte) (((c2 >> 6) & 63) | 128);
                if (i11 == i4) {
                    throw null;
                }
                i3 += 3;
                bArr[i11] = (byte) ((c2 & '?') | 128);
            }
        }
    }

    public static tva l(CharSequence charSequence, wzp wzpVar, tva tvaVar) {
        int length = charSequence.length();
        if (length == 0) {
            return tvaVar;
        }
        int i = tvaVar.b;
        int i2 = i + length;
        byte[] bArr = tvaVar.a;
        return i2 > bArr.length ? k(charSequence, 0, length, bArr, i, bArr.length, wzpVar, tvaVar) : j(charSequence, 0, length, wzpVar, tvaVar);
    }

    public static tva m(CharSequence charSequence, boolean z, wzp wzpVar, tva tvaVar) {
        throw null;
    }

    public static tva n(CharSequence charSequence, int i, int i2, wzp wzpVar, tva tvaVar) {
        throw null;
    }

    public static tva o(CharSequence charSequence, int i, int i2, int i3, int i4, wzp wzpVar, tva tvaVar) {
        throw null;
    }

    public static tva p(CharSequence charSequence, wzp wzpVar, tva tvaVar) {
        int length = charSequence.length();
        if (length != 0) {
            return length < 43 ? n(charSequence, 0, length, wzpVar, tvaVar) : length < 5462 ? o(charSequence, 0, length, 128, 2, wzpVar, tvaVar) : length < 699051 ? o(charSequence, 0, length, 16384, 3, wzpVar, tvaVar) : length < 89478486 ? o(charSequence, 0, length, 2097152, 4, wzpVar, tvaVar) : o(charSequence, 0, length, 268435456, 5, wzpVar, tvaVar);
        }
        int i = tvaVar.b;
        byte[] bArr = tvaVar.a;
        if (i == bArr.length) {
            throw null;
        }
        tvaVar.b = i + 1;
        bArr[i] = 0;
        throw null;
    }
}
