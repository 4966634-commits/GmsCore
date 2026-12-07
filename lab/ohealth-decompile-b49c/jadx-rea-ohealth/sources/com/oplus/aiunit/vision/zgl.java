package com.oplus.aiunit.vision;

import java.io.IOException;

/* loaded from: classes12.dex */
public final class zgl {
    public static tva a(CharSequence charSequence, wzp wzpVar, tva tvaVar) throws IOException {
        if (charSequence.length() == 0) {
            return tvaVar;
        }
        int i = tvaVar.b;
        int length = tvaVar.a.length;
        throw null;
    }

    public static tva b(double d, wzp wzpVar, tva tvaVar) throws IOException {
        return a(Double.toString(d), wzpVar, tvaVar);
    }

    public static tva c(float f, wzp wzpVar, tva tvaVar) throws IOException {
        return a(Float.toString(f), wzpVar, tvaVar);
    }

    public static tva d(int i, wzp wzpVar, tva tvaVar) throws IOException {
        if (i == Integer.MIN_VALUE) {
            int length = spl.e.length;
            throw null;
        }
        if (i < 0) {
            i = -i;
        }
        spl.c(i);
        throw null;
    }

    public static tva e(long j, wzp wzpVar, tva tvaVar) throws IOException {
        if (j == Long.MIN_VALUE) {
            int length = spl.f.length;
            throw null;
        }
        if (j < 0) {
            j = -j;
        }
        spl.d(j);
        throw null;
    }

    public static tva f(CharSequence charSequence, wzp wzpVar, tva tvaVar) throws IOException {
        int length = charSequence.length();
        if (length == 0) {
            return tvaVar;
        }
        byte[] bArr = tvaVar.a;
        int length2 = bArr.length;
        int i = tvaVar.b;
        int i2 = 0;
        do {
            int i3 = i2 + 1;
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt < 128) {
                if (i == length2) {
                    throw null;
                }
                bArr[i] = (byte) cCharAt;
                i++;
            } else if (cCharAt < 2048) {
                if (i + 2 > length2) {
                    throw null;
                }
                int i4 = i + 1;
                bArr[i] = (byte) (((cCharAt >> 6) & 31) | 192);
                i += 2;
                bArr[i4] = (byte) ((cCharAt & '?') | 128);
            } else if (Character.isHighSurrogate(cCharAt) && i3 < length && Character.isLowSurrogate(charSequence.charAt(i3))) {
                if (i + 4 > bArr.length) {
                    throw null;
                }
                int codePoint = Character.toCodePoint(cCharAt, charSequence.charAt(i3));
                bArr[i] = (byte) (((codePoint >> 18) & 7) | 240);
                bArr[i + 1] = (byte) (((codePoint >> 12) & 63) | 128);
                int i5 = i + 3;
                bArr[i + 2] = (byte) (((codePoint >> 6) & 63) | 128);
                i += 4;
                bArr[i5] = (byte) ((codePoint & 63) | 128);
                i2 += 2;
            } else {
                if (i + 3 > length2) {
                    throw null;
                }
                bArr[i] = (byte) (((cCharAt >> '\f') & 15) | 224);
                int i6 = i + 2;
                bArr[i + 1] = (byte) (((cCharAt >> 6) & 63) | 128);
                i += 3;
                bArr[i6] = (byte) ((cCharAt & '?') | 128);
            }
            i2 = i3;
        } while (i2 < length);
        throw null;
    }

    public static tva g(CharSequence charSequence, boolean z, wzp wzpVar, tva tvaVar) throws IOException {
        throw null;
    }

    public static tva h(CharSequence charSequence, int i, int i2, wzp wzpVar, tva tvaVar) throws IOException {
        throw null;
    }

    public static tva i(CharSequence charSequence, int i, int i2, int i3, int i4, wzp wzpVar, tva tvaVar) throws IOException {
        throw null;
    }

    public static tva j(CharSequence charSequence, wzp wzpVar, tva tvaVar) throws IOException {
        int length = charSequence.length();
        if (length != 0) {
            return length < 43 ? h(charSequence, 0, length, wzpVar, tvaVar) : length < 5462 ? i(charSequence, 0, length, 128, 2, wzpVar, tvaVar) : length < 699051 ? i(charSequence, 0, length, 16384, 3, wzpVar, tvaVar) : length < 89478486 ? i(charSequence, 0, length, 2097152, 4, wzpVar, tvaVar) : i(charSequence, 0, length, 268435456, 5, wzpVar, tvaVar);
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
