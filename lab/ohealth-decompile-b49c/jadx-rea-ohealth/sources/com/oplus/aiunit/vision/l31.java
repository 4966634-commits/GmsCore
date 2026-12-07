package com.oplus.aiunit.vision;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kotlin.io.encoding.Base64;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.language.Soundex;

/* loaded from: classes7.dex */
public class l31 {

    public static class a {
        public static final int[] c;
        public static final int[] d;
        public static final a e;
        public static final a f;
        public static final a g;
        public final boolean a;
        public final boolean b;

        static {
            int[] iArr = new int[256];
            c = iArr;
            Arrays.fill(iArr, -1);
            for (int i = 0; i < b.e.length; i++) {
                c[b.e[i]] = i;
            }
            c[61] = -2;
            int[] iArr2 = new int[256];
            d = iArr2;
            Arrays.fill(iArr2, -1);
            for (int i2 = 0; i2 < b.f.length; i2++) {
                d[b.f[i2]] = i2;
            }
            d[61] = -2;
            e = new a(false, false);
            f = new a(true, false);
            g = new a(false, true);
        }

        public a(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        public byte[] a(String str) {
            return b(str.getBytes(StandardCharsets.ISO_8859_1));
        }

        public byte[] b(byte[] bArr) {
            int iD = d(bArr, 0, bArr.length);
            byte[] bArr2 = new byte[iD];
            int iC = c(bArr, 0, bArr.length, bArr2);
            return iC != iD ? Arrays.copyOf(bArr2, iC) : bArr2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x008e, code lost:
        
            if (r6 != 18) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00dc, code lost:
        
            if (r6 != 6) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00de, code lost:
        
            r22[r7] = (byte) (r8 >> 16);
            r7 = r7 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00e7, code lost:
        
            if (r6 != 0) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00e9, code lost:
        
            r3 = r7 + 1;
            r22[r7] = (byte) (r8 >> 16);
            r7 = r7 + 2;
            r22[r3] = (byte) (r8 >> 8);
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00fa, code lost:
        
            if (r6 == 12) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00fc, code lost:
        
            if (r5 >= r21) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0100, code lost:
        
            if (r18.b == false) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0102, code lost:
        
            r4 = r2[r19[r5] & 255];
            r5 = r5 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x010b, code lost:
        
            if (r4 >= 0) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0124, code lost:
        
            throw new java.lang.IllegalArgumentException("Input byte array has incorrect ending byte at " + r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x0125, code lost:
        
            return r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x012d, code lost:
        
            throw new java.lang.IllegalArgumentException("Last unit does not have enough valid bits");
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0073 A[PHI: r5 r7
  0x0073: PHI (r5v6 int) = (r5v1 int), (r5v1 int), (r5v14 int) binds: [B:9:0x001a, B:11:0x001e, B:18:0x006f] A[DONT_GENERATE, DONT_INLINE]
  0x0073: PHI (r7v6 int) = (r7v1 int), (r7v1 int), (r7v9 int) binds: [B:9:0x001a, B:11:0x001e, B:18:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int c(byte[] bArr, int i, int i2, byte[] bArr2) {
            int[] iArr = this.a ? d : c;
            int i3 = i;
            int i4 = 0;
            int i5 = 0;
            int i6 = 18;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                if (i6 != 18 || i3 + 4 >= i2) {
                    int i7 = i3 + 1;
                    int i8 = iArr[bArr[i3] & 255];
                    if (i8 >= 0) {
                        int i9 = (i8 << i6) | i5;
                        i6 -= 6;
                        if (i6 < 0) {
                            bArr2[i4] = (byte) (i9 >> 16);
                            int i10 = i4 + 2;
                            bArr2[i4 + 1] = (byte) (i9 >> 8);
                            i4 += 3;
                            bArr2[i10] = (byte) i9;
                            i5 = 0;
                            i6 = 18;
                        } else {
                            i5 = i9;
                        }
                    } else if (i8 == -2) {
                        if (i6 == 6) {
                            if (i7 != i2) {
                                i3 += 2;
                                if (bArr[i7] == 61) {
                                }
                            }
                            throw new IllegalArgumentException("Input byte array has wrong 4-byte ending unit");
                        }
                        i3 = i7;
                    } else if (!this.b) {
                        throw new IllegalArgumentException("Illegal base64 character " + Integer.toString(bArr[i3], 16));
                    }
                    i3 = i7;
                } else {
                    int i11 = ((i2 - i3) & (-4)) + i3;
                    while (i3 < i11) {
                        int i12 = iArr[bArr[i3] & 255];
                        int i13 = iArr[bArr[i3 + 1] & 255];
                        int i14 = iArr[bArr[i3 + 2] & 255];
                        int i15 = i3 + 4;
                        int i16 = iArr[bArr[i3 + 3] & 255];
                        if ((i12 | i13 | i14 | i16) < 0) {
                            break;
                        }
                        int i17 = (i12 << 18) | (i13 << 12) | (i14 << 6) | i16;
                        bArr2[i4] = (byte) (i17 >> 16);
                        int i18 = i4 + 2;
                        bArr2[i4 + 1] = (byte) (i17 >> 8);
                        i4 += 3;
                        bArr2[i18] = (byte) i17;
                        i3 = i15;
                    }
                    if (i3 >= i2) {
                        break;
                    }
                }
            }
        }

        public final int d(byte[] bArr, int i, int i2) {
            int i3;
            int[] iArr = this.a ? d : c;
            int i4 = i2 - i;
            int i5 = 0;
            if (i4 == 0) {
                return 0;
            }
            if (i4 < 2) {
                if (this.b && iArr[0] == -1) {
                    return 0;
                }
                throw new IllegalArgumentException("Input byte[] should at least have 2 bytes for base64 bytes");
            }
            if (this.b) {
                int i6 = 0;
                while (true) {
                    if (i >= i2) {
                        break;
                    }
                    int i7 = i + 1;
                    int i8 = bArr[i] & 255;
                    if (i8 == 61) {
                        i4 -= (i2 - i7) + 1;
                        break;
                    }
                    if (iArr[i8] == -1) {
                        i6++;
                    }
                    i = i7;
                }
                i4 -= i6;
            } else if (bArr[i2 - 1] == 61) {
                i5 = bArr[i2 - 2] == 61 ? 2 : 1;
            }
            if (i5 == 0 && (i3 = i4 & 3) != 0) {
                i5 = 4 - i3;
            }
            return (((i4 + 3) / 4) * 3) - i5;
        }
    }

    public static class b {
        public static final byte[] g;
        public static final b j;
        public final byte[] a;
        public final int b;
        public final boolean c;
        public final boolean d;
        public static final char[] e = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        public static final char[] f = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', Soundex.SILENT_MARKER, '_'};
        public static final b h = new b(false, null, -1, true);
        public static final b i = new b(true, null, -1, true);

        static {
            byte[] bArr = {13, 10};
            g = bArr;
            j = new b(false, bArr, 76, true);
        }

        public b(boolean z, byte[] bArr, int i2, boolean z2) {
            this.c = z;
            this.a = bArr;
            this.b = i2;
            this.d = z2;
        }

        public byte[] c(byte[] bArr) {
            int iG = g(bArr.length);
            byte[] bArr2 = new byte[iG];
            int iD = d(bArr, 0, bArr.length, bArr2);
            return iD != iG ? Arrays.copyOf(bArr2, iD) : bArr2;
        }

        public final int d(byte[] bArr, int i2, int i3, byte[] bArr2) {
            char[] cArr = this.c ? f : e;
            int i4 = ((i3 - i2) / 3) * 3;
            int i5 = i2 + i4;
            int i6 = this.b;
            if (i6 > 0 && i4 > (i6 / 4) * 3) {
                i4 = (i6 / 4) * 3;
            }
            int i7 = i2;
            int i8 = 0;
            while (i7 < i5) {
                int iMin = Math.min(i7 + i4, i5);
                b bVar = this;
                byte[] bArr3 = bArr;
                byte[] bArr4 = bArr2;
                bVar.e(bArr3, i7, iMin, bArr4, i8, this.c);
                int i9 = ((iMin - i7) / 3) * 4;
                i8 += i9;
                if (i9 == bVar.b && iMin < i3) {
                    byte[] bArr5 = bVar.a;
                    int length = bArr5.length;
                    int i10 = 0;
                    while (i10 < length) {
                        bArr4[i8] = bArr5[i10];
                        i10++;
                        i8++;
                    }
                }
                this = bVar;
                bArr = bArr3;
                i7 = iMin;
                bArr2 = bArr4;
            }
            b bVar2 = this;
            byte[] bArr6 = bArr;
            byte[] bArr7 = bArr2;
            if (i7 >= i3) {
                return i8;
            }
            int i11 = i7 + 1;
            int i12 = bArr6[i7] & 255;
            int i13 = i8 + 1;
            bArr7[i8] = (byte) cArr[i12 >> 2];
            if (i11 == i3) {
                int i14 = i8 + 2;
                bArr7[i13] = (byte) cArr[(i12 << 4) & 63];
                if (!bVar2.d) {
                    return i14;
                }
                int i15 = i8 + 3;
                bArr7[i14] = Base64.padSymbol;
                int i16 = i8 + 4;
                bArr7[i15] = Base64.padSymbol;
                return i16;
            }
            int i17 = bArr6[i11] & 255;
            bArr7[i13] = (byte) cArr[((i12 << 4) & 63) | (i17 >> 4)];
            int i18 = i8 + 3;
            bArr7[i8 + 2] = (byte) cArr[(i17 << 2) & 63];
            if (!bVar2.d) {
                return i18;
            }
            int i19 = i8 + 4;
            bArr7[i18] = Base64.padSymbol;
            return i19;
        }

        public final void e(byte[] bArr, int i2, int i3, byte[] bArr2, int i4, boolean z) {
            char[] cArr = z ? f : e;
            while (i2 < i3) {
                int i5 = i2 + 2;
                int i6 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16);
                i2 += 3;
                int i7 = i6 | (bArr[i5] & 255);
                bArr2[i4] = (byte) cArr[(i7 >>> 18) & 63];
                bArr2[i4 + 1] = (byte) cArr[(i7 >>> 12) & 63];
                int i8 = i4 + 3;
                bArr2[i4 + 2] = (byte) cArr[(i7 >>> 6) & 63];
                i4 += 4;
                bArr2[i8] = (byte) cArr[i7 & 63];
            }
        }

        public String f(byte[] bArr) {
            byte[] bArrC = c(bArr);
            return new String(bArrC, 0, 0, bArrC.length);
        }

        public final int g(int i2) {
            int i3;
            if (this.d) {
                i3 = ((i2 + 2) / 3) * 4;
            } else {
                int i4 = i2 % 3;
                i3 = ((i2 / 3) * 4) + (i4 == 0 ? 0 : i4 + 1);
            }
            int i5 = this.b;
            return i5 > 0 ? i3 + (((i3 - 1) / i5) * this.a.length) : i3;
        }
    }

    public static a a() {
        return a.e;
    }

    public static b b() {
        return b.h;
    }
}
