package com.google.common.io;

import com.google.android.gms.internal.wear_companion.zzfjm;
import com.oplus.aiunit.vision.hda;
import com.oplus.aiunit.vision.jse;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes4.dex */
public abstract class BaseEncoding {
    public static final BaseEncoding a = new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
    public static final BaseEncoding b = new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
    public static final BaseEncoding c = new d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
    public static final BaseEncoding d = new d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
    public static final BaseEncoding e = new b("base16()", "0123456789ABCDEF");

    public static final class DecodingException extends IOException {
        public DecodingException(String str) {
            super(str);
        }
    }

    public static final class a {
        public final String a;
        public final char[] b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final byte[] g;
        public final boolean[] h;
        public final boolean i;

        public a(String str, char[] cArr) {
            this(str, cArr, b(cArr), false);
        }

        public static byte[] b(char[] cArr) {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i = 0; i < cArr.length; i++) {
                char c = cArr[i];
                boolean z = true;
                jse.f(c < 128, "Non-ASCII character: %s", c);
                if (bArr[c] != -1) {
                    z = false;
                }
                jse.f(z, "Duplicate character: %s", c);
                bArr[c] = (byte) i;
            }
            return bArr;
        }

        public char c(int i) {
            return this.b[i];
        }

        public boolean d(char c) {
            byte[] bArr = this.g;
            return c < bArr.length && bArr[c] != -1;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.i == aVar.i && Arrays.equals(this.b, aVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.b) + (this.i ? zzfjm.zzp : 1237);
        }

        public String toString() {
            return this.a;
        }

        public a(String str, char[] cArr, byte[] bArr, boolean z) {
            this.a = (String) jse.s(str);
            this.b = (char[]) jse.s(cArr);
            try {
                int iF = hda.f(cArr.length, RoundingMode.UNNECESSARY);
                this.d = iF;
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iF);
                int i = 1 << (3 - iNumberOfTrailingZeros);
                this.e = i;
                this.f = iF >> iNumberOfTrailingZeros;
                this.c = cArr.length - 1;
                this.g = bArr;
                boolean[] zArr = new boolean[i];
                for (int i2 = 0; i2 < this.f; i2++) {
                    zArr[hda.c(i2 * 8, this.d, RoundingMode.CEILING)] = true;
                }
                this.h = zArr;
                this.i = z;
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
            }
        }
    }

    public static final class b extends d {
        public final char[] h;

        public b(String str, String str2) {
            this(new a(str, str2.toCharArray()));
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        public void d(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
            jse.s(appendable);
            jse.x(i, i + i2, bArr.length);
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = bArr[i + i3] & 255;
                appendable.append(this.h[i4]);
                appendable.append(this.h[i4 | 256]);
            }
        }

        @Override // com.google.common.io.BaseEncoding.d
        public BaseEncoding h(a aVar, Character ch) {
            return new b(aVar);
        }

        public b(a aVar) {
            super(aVar, null);
            this.h = new char[512];
            jse.d(aVar.b.length == 16);
            for (int i = 0; i < 256; i++) {
                this.h[i] = aVar.c(i >>> 4);
                this.h[i | 256] = aVar.c(i & 15);
            }
        }
    }

    public static final class c extends d {
        public c(String str, String str2, Character ch) {
            this(new a(str, str2.toCharArray()), ch);
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        public void d(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
            jse.s(appendable);
            int i3 = i + i2;
            jse.x(i, i3, bArr.length);
            while (i2 >= 3) {
                int i4 = i + 2;
                int i5 = ((bArr[i + 1] & 255) << 8) | ((bArr[i] & 255) << 16);
                i += 3;
                int i6 = i5 | (bArr[i4] & 255);
                appendable.append(this.f.c(i6 >>> 18));
                appendable.append(this.f.c((i6 >>> 12) & 63));
                appendable.append(this.f.c((i6 >>> 6) & 63));
                appendable.append(this.f.c(i6 & 63));
                i2 -= 3;
            }
            if (i < i3) {
                g(appendable, bArr, i, i3 - i);
            }
        }

        @Override // com.google.common.io.BaseEncoding.d
        public BaseEncoding h(a aVar, Character ch) {
            return new c(aVar, ch);
        }

        public c(a aVar, Character ch) {
            super(aVar, ch);
            jse.d(aVar.b.length == 64);
        }
    }

    public static class d extends BaseEncoding {
        public final a f;
        public final Character g;

        public d(String str, String str2, Character ch) {
            this(new a(str, str2.toCharArray()), ch);
        }

        @Override // com.google.common.io.BaseEncoding
        public void d(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
            jse.s(appendable);
            jse.x(i, i + i2, bArr.length);
            int i3 = 0;
            while (i3 < i2) {
                g(appendable, bArr, i + i3, Math.min(this.f.f, i2 - i3));
                i3 += this.f.f;
            }
        }

        @Override // com.google.common.io.BaseEncoding
        public int e(int i) {
            a aVar = this.f;
            return aVar.e * hda.c(i, aVar.f, RoundingMode.CEILING);
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f.equals(dVar.f) && Objects.equals(this.g, dVar.g)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding f() {
            return this.g == null ? this : h(this.f, null);
        }

        public void g(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
            jse.s(appendable);
            jse.x(i, i + i2, bArr.length);
            int i3 = 0;
            jse.d(i2 <= this.f.f);
            long j = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                j = (j | (bArr[i + i4] & 255)) << 8;
            }
            int i5 = ((i2 + 1) * 8) - this.f.d;
            while (i3 < i2 * 8) {
                a aVar = this.f;
                appendable.append(aVar.c(((int) (j >>> (i5 - i3))) & aVar.c));
                i3 += this.f.d;
            }
            if (this.g != null) {
                while (i3 < this.f.f * 8) {
                    appendable.append(this.g.charValue());
                    i3 += this.f.d;
                }
            }
        }

        public BaseEncoding h(a aVar, Character ch) {
            return new d(aVar, ch);
        }

        public int hashCode() {
            return Objects.hashCode(this.g) ^ this.f.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("BaseEncoding.");
            sb.append(this.f);
            if (8 % this.f.d != 0) {
                if (this.g == null) {
                    sb.append(".omitPadding()");
                } else {
                    sb.append(".withPadChar('");
                    sb.append(this.g);
                    sb.append("')");
                }
            }
            return sb.toString();
        }

        public d(a aVar, Character ch) {
            this.f = (a) jse.s(aVar);
            jse.m(ch == null || !aVar.d(ch.charValue()), "Padding character %s was already in alphabet", ch);
            this.g = ch;
        }
    }

    public static BaseEncoding a() {
        return a;
    }

    public String b(byte[] bArr) {
        return c(bArr, 0, bArr.length);
    }

    public final String c(byte[] bArr, int i, int i2) {
        jse.x(i, i + i2, bArr.length);
        StringBuilder sb = new StringBuilder(e(i2));
        try {
            d(sb, bArr, i, i2);
            return sb.toString();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public abstract void d(Appendable appendable, byte[] bArr, int i, int i2) throws IOException;

    public abstract int e(int i);

    public abstract BaseEncoding f();
}
