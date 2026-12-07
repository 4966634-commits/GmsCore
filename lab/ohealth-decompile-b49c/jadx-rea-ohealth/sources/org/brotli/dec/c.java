package org.brotli.dec;

import com.google.android.gms.internal.wear_companion.zzfjm;
import com.oplus.aiunit.vision.ao9;
import com.oplus.aiunit.vision.bo9;
import com.oplus.aiunit.vision.ctn;
import com.oplus.aiunit.vision.j96;
import com.oplus.aiunit.vision.rve;
import com.oplus.aiunit.vision.u64;
import com.oplus.aiunit.vision.x9o;
import java.io.IOException;

/* loaded from: classes12.dex */
public final class c {
    public static final int[] a = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};
    public static final int[] b = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};
    public static final int[] c = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};
    public static final int[] d = {131072, 131076, 131075, 196610, 131072, 131076, 131075, 262145, 131072, 131076, 131075, 196610, 131072, 131076, 131075, 262149};

    public static void a(d dVar) throws IOException {
        a aVar = dVar.c;
        byte[] bArr = dVar.d;
        int i = dVar.g;
        if (i <= 0) {
            a.k(aVar);
            dVar.a = 1;
            return;
        }
        int iMin = Math.min(dVar.Q - dVar.r, i);
        a.c(aVar, bArr, dVar.r, iMin);
        dVar.g -= iMin;
        int i2 = dVar.r + iMin;
        dVar.r = i2;
        int i3 = dVar.Q;
        if (i2 != i3) {
            a.k(aVar);
            dVar.a = 1;
        } else {
            dVar.b = 5;
            dVar.Y = i3;
            dVar.X = 0;
            dVar.a = 12;
        }
    }

    public static void b(d dVar, int i) {
        a aVar = dVar.c;
        int[] iArr = dVar.p;
        int i2 = i * 2;
        a.d(aVar);
        int[] iArr2 = dVar.e;
        int i3 = i * zzfjm.zzF;
        int iR = r(iArr2, i3, aVar);
        dVar.n[i] = m(dVar.f, i3, aVar);
        int i4 = iR == 1 ? iArr[i2 + 1] + 1 : iR == 0 ? iArr[i2] : iR - 2;
        int i5 = dVar.o[i];
        if (i4 >= i5) {
            i4 -= i5;
        }
        int i6 = i2 + 1;
        iArr[i2] = iArr[i6];
        iArr[i6] = i4;
    }

    public static void c(d dVar) {
        b(dVar, 1);
        dVar.F = dVar.l.c[dVar.p[3]];
    }

    public static int d(int i, byte[] bArr, a aVar) throws IOException {
        a.j(aVar);
        int iH = h(aVar) + 1;
        if (iH == 1) {
            x9o.a(bArr, 0, i);
            return iH;
        }
        int i2 = a.i(aVar, 1) == 1 ? a.i(aVar, 4) + 1 : 0;
        int[] iArr = new int[zzfjm.zzF];
        n(iH + i2, iArr, 0, aVar);
        int i3 = 0;
        while (i3 < i) {
            a.j(aVar);
            a.d(aVar);
            int iR = r(iArr, 0, aVar);
            if (iR == 0) {
                bArr[i3] = 0;
            } else if (iR <= i2) {
                for (int i4 = (1 << iR) + a.i(aVar, iR); i4 != 0; i4--) {
                    if (i3 >= i) {
                        throw new BrotliRuntimeException("Corrupted context map");
                    }
                    bArr[i3] = 0;
                    i3++;
                }
            } else {
                bArr[i3] = (byte) (iR - i2);
            }
            i3++;
        }
        if (a.i(aVar, 1) == 1) {
            j(bArr, i);
        }
        return iH;
    }

    public static void e(d dVar) {
        b(dVar, 2);
        dVar.C = dVar.p[5] << 2;
    }

    public static void f(d dVar) {
        b(dVar, 0);
        int i = dVar.p[1];
        int i2 = i << 6;
        dVar.B = i2;
        int i3 = dVar.A[i2] & 255;
        dVar.v = i3;
        dVar.w = dVar.k.c[i3];
        byte b2 = dVar.z[i];
        int[] iArr = u64.b;
        dVar.D = iArr[b2];
        dVar.E = iArr[b2 + 1];
    }

    public static void g(a aVar, d dVar) {
        boolean z = a.i(aVar, 1) == 1;
        dVar.h = z;
        dVar.g = 0;
        dVar.i = false;
        dVar.j = false;
        if (!z || a.i(aVar, 1) == 0) {
            int i = a.i(aVar, 2) + 4;
            if (i == 7) {
                dVar.j = true;
                if (a.i(aVar, 1) != 0) {
                    throw new BrotliRuntimeException("Corrupted reserved bit");
                }
                int i2 = a.i(aVar, 2);
                if (i2 == 0) {
                    return;
                }
                for (int i3 = 0; i3 < i2; i3++) {
                    int i4 = a.i(aVar, 8);
                    if (i4 == 0 && i3 + 1 == i2 && i2 > 1) {
                        throw new BrotliRuntimeException("Exuberant nibble");
                    }
                    dVar.g = (i4 << (i3 * 8)) | dVar.g;
                }
            } else {
                for (int i5 = 0; i5 < i; i5++) {
                    int i6 = a.i(aVar, 4);
                    if (i6 == 0 && i5 + 1 == i && i > 4) {
                        throw new BrotliRuntimeException("Exuberant nibble");
                    }
                    dVar.g = (i6 << (i5 * 4)) | dVar.g;
                }
            }
            dVar.g++;
            if (dVar.h) {
                return;
            }
            dVar.i = a.i(aVar, 1) == 1;
        }
    }

    public static int h(a aVar) {
        if (a.i(aVar, 1) == 0) {
            return 0;
        }
        int i = a.i(aVar, 3);
        if (i == 0) {
            return 1;
        }
        return a.i(aVar, i) + (1 << i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a4, code lost:
    
        throw new org.brotli.dec.BrotliRuntimeException("Invalid backward reference");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0333 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0333 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0139 A[LOOP:4: B:50:0x0139->B:176:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void i(d dVar) throws IOException {
        int i;
        char c2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = dVar.a;
        if (i8 == 0) {
            throw new IllegalStateException("Can't decompress until initialized");
        }
        if (i8 == 11) {
            throw new IllegalStateException("Can't decompress after close");
        }
        a aVar = dVar.c;
        int i9 = 1;
        int i10 = dVar.Q - 1;
        byte[] bArr = dVar.d;
        while (true) {
            int i11 = dVar.a;
            if (i11 == 10) {
                boolean z = i9;
                if (i11 == 10) {
                    if (dVar.g < 0) {
                        throw new BrotliRuntimeException("Invalid metablock length");
                    }
                    a.g(aVar);
                    a.a(dVar.c, z);
                    return;
                }
                return;
            }
            if (i11 != 12) {
                char c3 = 2;
                int i12 = 0;
                switch (i11) {
                    case 1:
                        i = i9;
                        if (dVar.g < 0) {
                            throw new BrotliRuntimeException("Invalid metablock length");
                        }
                        q(dVar);
                        i10 = dVar.Q - 1;
                        bArr = dVar.d;
                        break;
                    case 2:
                        p(dVar);
                        dVar.a = 3;
                        if (dVar.g > 0) {
                            dVar.a = i9;
                            i = i9;
                            break;
                        } else {
                            a.j(aVar);
                            if (dVar.n[i9] == 0) {
                                c(dVar);
                            }
                            int[] iArr = dVar.n;
                            iArr[i9] = iArr[i9] - i9;
                            a.d(aVar);
                            int iR = r(dVar.l.b, dVar.F, aVar);
                            int i13 = iR >>> 6;
                            dVar.G = 0;
                            if (i13 >= 2) {
                                i13 -= 2;
                                dVar.G = -1;
                            }
                            int i14 = rve.g[i13] + ((iR >>> 3) & 7);
                            int i15 = rve.h[i13] + (iR & 7);
                            dVar.y = rve.c[i14] + a.i(aVar, rve.d[i14]);
                            dVar.M = rve.e[i15] + a.i(aVar, rve.f[i15]);
                            dVar.x = 0;
                            dVar.a = 6;
                            if (dVar.u) {
                                int i16 = dVar.r;
                                int i17 = bArr[(i16 - 1) & i10] & 255;
                                int i18 = bArr[(i16 - 2) & i10] & 255;
                                while (true) {
                                    c2 = c3;
                                    if (dVar.x < dVar.y) {
                                        a.j(aVar);
                                        if (dVar.n[0] == 0) {
                                            f(dVar);
                                        }
                                        byte[] bArr2 = dVar.A;
                                        int i19 = dVar.B;
                                        int[] iArr2 = u64.a;
                                        i = i9;
                                        int i20 = bArr2[i19 + (iArr2[dVar.D + i17] | iArr2[dVar.E + i18])] & 255;
                                        dVar.n[0] = r5[0] - 1;
                                        a.d(aVar);
                                        bo9 bo9Var = dVar.k;
                                        int iR2 = r(bo9Var.b, bo9Var.c[i20], aVar);
                                        int i21 = dVar.r;
                                        bArr[i21] = (byte) iR2;
                                        dVar.x++;
                                        dVar.r = i21 + 1;
                                        if (i21 == i10) {
                                            dVar.b = 6;
                                            dVar.Y = dVar.Q;
                                            dVar.X = 0;
                                            dVar.a = 12;
                                        } else {
                                            i18 = i17;
                                            c3 = c2;
                                            i17 = iR2;
                                            i9 = i;
                                        }
                                    } else {
                                        i = i9;
                                    }
                                }
                            } else {
                                while (true) {
                                    if (dVar.x < dVar.y) {
                                        a.j(aVar);
                                        if (dVar.n[0] == 0) {
                                            f(dVar);
                                        }
                                        int[] iArr3 = dVar.n;
                                        iArr3[0] = iArr3[0] - i9;
                                        a.d(aVar);
                                        bArr[dVar.r] = (byte) r(dVar.k.b, dVar.w, aVar);
                                        dVar.x += i9;
                                        int i22 = dVar.r;
                                        dVar.r = i22 + 1;
                                        if (i22 == i10) {
                                            dVar.b = 6;
                                            dVar.Y = dVar.Q;
                                            dVar.X = 0;
                                            dVar.a = 12;
                                        }
                                    }
                                }
                                i = i9;
                                c2 = 2;
                            }
                            if (dVar.a == 6) {
                                continue;
                            } else {
                                int i23 = dVar.g - dVar.y;
                                dVar.g = i23;
                                if (i23 <= 0) {
                                    dVar.a = 3;
                                    break;
                                } else {
                                    if (dVar.G < 0) {
                                        a.j(aVar);
                                        if (dVar.n[c2] == 0) {
                                            e(dVar);
                                        }
                                        dVar.n[c2] = r3[c2] - 1;
                                        a.d(aVar);
                                        bo9 bo9Var2 = dVar.m;
                                        int[] iArr4 = bo9Var2.b;
                                        int[] iArr5 = bo9Var2.c;
                                        byte[] bArr3 = dVar.H;
                                        int i24 = dVar.C;
                                        int i25 = dVar.M;
                                        int iR3 = r(iArr4, iArr5[bArr3[i24 + (i25 > 4 ? 3 : i25 - 2)] & 255], aVar);
                                        dVar.G = iR3;
                                        int i26 = dVar.I;
                                        if (iR3 >= i26) {
                                            int i27 = iR3 - i26;
                                            int i28 = dVar.J & i27;
                                            int i29 = i27 >>> dVar.K;
                                            dVar.G = i29;
                                            int i30 = (i29 >>> 1) + 1;
                                            dVar.G = i26 + i28 + ((((((i29 & 1) + 2) << i30) - 4) + a.i(aVar, i30)) << dVar.K);
                                        }
                                    }
                                    int iT = t(dVar.G, dVar.q, dVar.t);
                                    dVar.L = iT;
                                    if (iT < 0) {
                                        throw new BrotliRuntimeException("Negative distance");
                                    }
                                    int i31 = dVar.s;
                                    int i32 = dVar.O;
                                    if (i31 == i32 || (i2 = dVar.r) >= i32) {
                                        dVar.s = i32;
                                    } else {
                                        dVar.s = i2;
                                    }
                                    dVar.N = dVar.r;
                                    if (iT > dVar.s) {
                                        dVar.a = 9;
                                        break;
                                    } else {
                                        if (dVar.G > 0) {
                                            int[] iArr6 = dVar.q;
                                            int i33 = dVar.t;
                                            iArr6[i33 & 3] = iT;
                                            dVar.t = i33 + 1;
                                        }
                                        if (dVar.M > dVar.g) {
                                            throw new BrotliRuntimeException("Invalid backward reference");
                                        }
                                        dVar.x = 0;
                                        dVar.a = 7;
                                        int i34 = dVar.r;
                                        i3 = (i34 - dVar.L) & i10;
                                        i4 = dVar.M - dVar.x;
                                        if (i3 + i4 < i10 || i34 + i4 >= i10) {
                                            do {
                                                i5 = dVar.x;
                                                if (i5 >= dVar.M) {
                                                    i6 = dVar.r;
                                                    bArr[i6] = bArr[(i6 - dVar.L) & i10];
                                                    dVar.g--;
                                                    dVar.x = i5 + 1;
                                                    dVar.r = i6 + 1;
                                                }
                                            } while (i6 != i10);
                                            i7 = 7;
                                            dVar.b = 7;
                                            dVar.Y = dVar.Q;
                                            dVar.X = 0;
                                            dVar.a = 12;
                                            if (dVar.a != i7) {
                                                break;
                                            } else {
                                                dVar.a = 3;
                                                break;
                                            }
                                        } else {
                                            while (i12 < i4) {
                                                bArr[i34] = bArr[i3];
                                                i12++;
                                                i34++;
                                                i3++;
                                            }
                                            dVar.x += i4;
                                            dVar.g -= i4;
                                            dVar.r += i4;
                                        }
                                        i7 = 7;
                                        if (dVar.a != i7) {
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    case 3:
                        if (dVar.g > 0) {
                        }
                        break;
                    case 4:
                        while (dVar.g > 0) {
                            a.j(aVar);
                            a.i(aVar, 8);
                            dVar.g -= i9;
                        }
                        dVar.a = i9;
                        i = i9;
                        break;
                    case 5:
                        a(dVar);
                        i = i9;
                        break;
                    case 6:
                        if (dVar.u) {
                        }
                        if (dVar.a == 6) {
                        }
                        break;
                    case 7:
                        i = i9;
                        int i342 = dVar.r;
                        i3 = (i342 - dVar.L) & i10;
                        i4 = dVar.M - dVar.x;
                        if (i3 + i4 < i10) {
                            do {
                                i5 = dVar.x;
                                if (i5 >= dVar.M) {
                                }
                            } while (i6 != i10);
                            i7 = 7;
                            dVar.b = 7;
                            dVar.Y = dVar.Q;
                            dVar.X = 0;
                            dVar.a = 12;
                            if (dVar.a != i7) {
                            }
                            break;
                        }
                        break;
                    case 8:
                        int i35 = dVar.Q;
                        System.arraycopy(bArr, i35, bArr, 0, dVar.N - i35);
                        dVar.a = 3;
                        i = i9;
                        break;
                    case 9:
                        int i36 = dVar.M;
                        if (i36 < 4 || i36 > 24) {
                            break;
                        } else {
                            int i37 = j96.a[i36];
                            int i38 = (dVar.L - dVar.s) - i9;
                            int i39 = j96.b[i36];
                            int i40 = ((i9 << i39) - i9) & i38;
                            int i41 = i38 >>> i39;
                            int i42 = i37 + (i40 * i36);
                            ctn[] ctnVarArr = ctn.d;
                            if (i41 >= ctnVarArr.length) {
                                throw new BrotliRuntimeException("Invalid backward reference");
                            }
                            int iB = ctn.b(bArr, dVar.N, j96.a(), i42, dVar.M, ctnVarArr[i41]);
                            int i43 = dVar.N + iB;
                            dVar.N = i43;
                            dVar.r += iB;
                            dVar.g -= iB;
                            int i44 = dVar.Q;
                            if (i43 >= i44) {
                                dVar.b = 8;
                                dVar.Y = i44;
                                dVar.X = 0;
                                dVar.a = 12;
                            } else {
                                dVar.a = 3;
                            }
                            i = i9;
                            break;
                        }
                        break;
                    default:
                        throw new BrotliRuntimeException("Unexpected state " + dVar.a);
                }
            } else {
                i = i9;
                if (!u(dVar)) {
                    return;
                }
                int i45 = dVar.r;
                int i46 = dVar.O;
                if (i45 >= i46) {
                    dVar.s = i46;
                }
                dVar.r = i45 & i10;
                dVar.a = dVar.b;
            }
            i9 = i;
        }
    }

    public static void j(byte[] bArr, int i) {
        int[] iArr = new int[256];
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = bArr[i3] & 255;
            bArr[i3] = (byte) iArr[i4];
            if (i4 != 0) {
                l(iArr, i4);
            }
        }
    }

    public static void k(d dVar) {
        int i;
        int i2 = dVar.P;
        long j = i2;
        long j2 = dVar.R;
        if (j > j2) {
            while (true) {
                int i3 = i2 >> 1;
                if (i3 <= ((int) j2) + dVar.S.length) {
                    break;
                } else {
                    i2 = i3;
                }
            }
            if (!dVar.h && i2 < 16384 && dVar.P >= 16384) {
                i2 = 16384;
            }
        }
        int i4 = dVar.Q;
        if (i2 <= i4) {
            return;
        }
        byte[] bArr = new byte[i2 + 37];
        byte[] bArr2 = dVar.d;
        if (bArr2 != null) {
            System.arraycopy(bArr2, 0, bArr, 0, i4);
        } else {
            byte[] bArr3 = dVar.S;
            if (bArr3.length != 0) {
                int length = bArr3.length;
                int i5 = dVar.O;
                if (length > i5) {
                    i = length - i5;
                } else {
                    i5 = length;
                    i = 0;
                }
                System.arraycopy(bArr3, i, bArr, 0, i5);
                dVar.r = i5;
                dVar.T = i5;
            }
        }
        dVar.d = bArr;
        dVar.Q = i2;
    }

    public static void l(int[] iArr, int i) {
        int i2 = iArr[i];
        while (i > 0) {
            iArr[i] = iArr[i - 1];
            i--;
        }
        iArr[0] = i2;
    }

    public static int m(int[] iArr, int i, a aVar) {
        a.d(aVar);
        int iR = r(iArr, i, aVar);
        return rve.a[iR] + a.i(aVar, rve.b[iR]);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n(int i, int[] iArr, int i2, a aVar) throws IOException {
        int i3;
        int i4;
        int i5;
        a.j(aVar);
        int[] iArr2 = new int[i];
        int i6 = a.i(aVar, 2);
        boolean z = true;
        if (i6 == 1) {
            int i7 = i - 1;
            int[] iArr3 = new int[4];
            int i8 = a.i(aVar, 2) + 1;
            int i9 = 0;
            while (i7 != 0) {
                i7 >>= 1;
                i9++;
            }
            for (int i10 = 0; i10 < i8; i10++) {
                int i11 = a.i(aVar, i9) % i;
                iArr3[i10] = i11;
                iArr2[i11] = 2;
            }
            iArr2[iArr3[0]] = 1;
            if (i8 != 1) {
                if (i8 == 2) {
                    int i12 = iArr3[0];
                    int i13 = iArr3[1];
                    z = i12 != i13;
                    iArr2[i13] = 1;
                } else if (i8 != 3) {
                    int i14 = iArr3[0];
                    int i15 = iArr3[1];
                    boolean z2 = (i14 == i15 || i14 == (i4 = iArr3[2]) || i14 == (i5 = iArr3[3]) || i15 == i4 || i15 == i5 || i4 == i5) ? false : true;
                    if (a.i(aVar, 1) == 1) {
                        iArr2[iArr3[2]] = 3;
                        iArr2[iArr3[3]] = 3;
                    } else {
                        iArr2[iArr3[0]] = 2;
                    }
                    z = z2;
                } else {
                    int i16 = iArr3[0];
                    int i17 = iArr3[1];
                    if (i16 != i17 && i16 != (i3 = iArr3[2]) && i17 != i3) {
                        z = true;
                    }
                }
            }
            if (z) {
                throw new BrotliRuntimeException("Can't readHuffmanCode");
            }
            ao9.a(iArr, i2, 8, iArr2, i);
            return;
        }
        int[] iArr4 = new int[18];
        int i18 = 0;
        int i19 = 32;
        while (i6 < 18 && i19 > 0) {
            int i20 = a[i6];
            a.d(aVar);
            long j = aVar.f;
            int i21 = aVar.g;
            int i22 = d[((int) (j >>> i21)) & 15];
            aVar.g = i21 + (i22 >> 16);
            int i23 = i22 & 65535;
            iArr4[i20] = i23;
            if (i23 != 0) {
                i19 -= 32 >> i23;
                i18++;
            }
            i6++;
        }
        z = i18 == 1 || i19 == 0;
        o(iArr4, i, iArr2, aVar);
        z = z;
        if (z) {
        }
    }

    public static void o(int[] iArr, int i, int[] iArr2, a aVar) throws IOException {
        int[] iArr3 = new int[32];
        ao9.a(iArr3, 0, 5, iArr, 18);
        int i2 = 8;
        int i3 = 32768;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < i && i3 > 0) {
            a.j(aVar);
            a.d(aVar);
            long j = aVar.f;
            int i7 = aVar.g;
            int i8 = iArr3[((int) (j >>> i7)) & 31];
            aVar.g = i7 + (i8 >> 16);
            int i9 = i8 & 65535;
            if (i9 < 16) {
                int i10 = i4 + 1;
                iArr2[i4] = i9;
                if (i9 != 0) {
                    i3 -= 32768 >> i9;
                    i4 = i10;
                    i2 = i9;
                } else {
                    i4 = i10;
                }
                i6 = 0;
            } else {
                int i11 = i9 - 14;
                int i12 = i9 == 16 ? i2 : 0;
                if (i5 != i12) {
                    i6 = 0;
                    i5 = i12;
                }
                int i13 = (i6 > 0 ? (i6 - 2) << i11 : i6) + a.i(aVar, i11) + 3;
                int i14 = i13 - i6;
                if (i4 + i14 > i) {
                    throw new BrotliRuntimeException("symbol + repeatDelta > numSymbols");
                }
                int i15 = 0;
                while (i15 < i14) {
                    iArr2[i4] = i5;
                    i15++;
                    i4++;
                }
                if (i5 != 0) {
                    i3 -= i14 << (15 - i5);
                }
                i6 = i13;
            }
        }
        if (i3 != 0) {
            throw new BrotliRuntimeException("Unused space");
        }
        x9o.b(iArr2, i4, i - i4);
    }

    public static void p(d dVar) throws IOException {
        int i;
        int[] iArr;
        a aVar = dVar.c;
        for (int i2 = 0; i2 < 3; i2++) {
            dVar.o[i2] = h(aVar) + 1;
            dVar.n[i2] = 268435456;
            int i3 = dVar.o[i2];
            if (i3 > 1) {
                int[] iArr2 = dVar.e;
                int i4 = i2 * zzfjm.zzF;
                n(i3 + 2, iArr2, i4, aVar);
                n(26, dVar.f, i4, aVar);
                dVar.n[i2] = m(dVar.f, i4, aVar);
            }
        }
        a.j(aVar);
        dVar.K = a.i(aVar, 2);
        int i5 = a.i(aVar, 4);
        int i6 = dVar.K;
        int i7 = (i5 << i6) + 16;
        dVar.I = i7;
        dVar.J = (1 << i6) - 1;
        int i8 = i7 + (48 << i6);
        dVar.z = new byte[dVar.o[0]];
        int i9 = 0;
        while (true) {
            i = dVar.o[0];
            if (i9 >= i) {
                break;
            }
            int iMin = Math.min(i9 + 96, i);
            while (i9 < iMin) {
                dVar.z[i9] = (byte) (a.i(aVar, 2) << 1);
                i9++;
            }
            a.j(aVar);
        }
        byte[] bArr = new byte[i << 6];
        dVar.A = bArr;
        int iD = d(i << 6, bArr, aVar);
        dVar.u = true;
        int i10 = 0;
        while (true) {
            iArr = dVar.o;
            if (i10 >= (iArr[0] << 6)) {
                break;
            }
            if (dVar.A[i10] != (i10 >> 6)) {
                dVar.u = false;
                break;
            }
            i10++;
        }
        int i11 = iArr[2];
        byte[] bArr2 = new byte[i11 << 2];
        dVar.H = bArr2;
        int iD2 = d(i11 << 2, bArr2, aVar);
        bo9.b(dVar.k, 256, iD);
        bo9.b(dVar.l, 704, dVar.o[1]);
        bo9.b(dVar.m, i8, iD2);
        bo9.a(dVar.k, aVar);
        bo9.a(dVar.l, aVar);
        bo9.a(dVar.m, aVar);
        dVar.B = 0;
        dVar.C = 0;
        int[] iArr3 = u64.b;
        byte b2 = dVar.z[0];
        dVar.D = iArr3[b2];
        dVar.E = iArr3[b2 + 1];
        dVar.v = 0;
        dVar.w = dVar.k.c[0];
        dVar.F = dVar.l.c[0];
        int[] iArr4 = dVar.p;
        iArr4[4] = 1;
        iArr4[2] = 1;
        iArr4[0] = 1;
        iArr4[5] = 0;
        iArr4[3] = 0;
        iArr4[1] = 0;
    }

    public static void q(d dVar) throws IOException {
        a aVar = dVar.c;
        if (dVar.h) {
            dVar.b = 10;
            dVar.Y = dVar.r;
            dVar.X = 0;
            dVar.a = 12;
            return;
        }
        bo9 bo9Var = dVar.k;
        bo9Var.b = null;
        bo9Var.c = null;
        bo9 bo9Var2 = dVar.l;
        bo9Var2.b = null;
        bo9Var2.c = null;
        bo9 bo9Var3 = dVar.m;
        bo9Var3.b = null;
        bo9Var3.c = null;
        a.j(aVar);
        g(aVar, dVar);
        if (dVar.g != 0 || dVar.j) {
            if (dVar.i || dVar.j) {
                a.g(aVar);
                dVar.a = dVar.j ? 4 : 5;
            } else {
                dVar.a = 2;
            }
            if (dVar.j) {
                return;
            }
            dVar.R += dVar.g;
            if (dVar.Q < dVar.P) {
                k(dVar);
            }
        }
    }

    public static int r(int[] iArr, int i, a aVar) {
        long j = aVar.f;
        int i2 = aVar.g;
        int i3 = (int) (j >>> i2);
        int i4 = i + (i3 & 255);
        int i5 = iArr[i4];
        int i6 = i5 >> 16;
        int i7 = i5 & 65535;
        if (i6 <= 8) {
            aVar.g = i2 + i6;
            return i7;
        }
        int i8 = iArr[i4 + i7 + ((i3 & ((1 << i6) - 1)) >>> 8)];
        aVar.g = i2 + (i8 >> 16) + 8;
        return i8 & 65535;
    }

    public static void s(d dVar, byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        dVar.S = bArr;
    }

    public static int t(int i, int[] iArr, int i2) {
        return i < 16 ? iArr[(i2 + b[i]) & 3] + c[i] : i - 15;
    }

    public static boolean u(d dVar) {
        int i = dVar.T;
        if (i != 0) {
            dVar.X += i;
            dVar.T = 0;
        }
        int iMin = Math.min(dVar.V - dVar.W, dVar.Y - dVar.X);
        if (iMin != 0) {
            System.arraycopy(dVar.d, dVar.X, dVar.Z, dVar.U + dVar.W, iMin);
            dVar.W += iMin;
            dVar.X += iMin;
        }
        return dVar.W < dVar.V;
    }
}
