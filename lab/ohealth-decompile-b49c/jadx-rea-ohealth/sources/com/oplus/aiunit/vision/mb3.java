package com.oplus.aiunit.vision;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes9.dex */
public final class mb3 extends zgd {
    public static final int[][] a = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};

    public static int h(ul1 ul1Var, int[] iArr, int i) throws NotFoundException {
        zgd.f(ul1Var, i, iArr);
        float f = 0.25f;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int[][] iArr2 = a;
            if (i3 >= iArr2.length) {
                break;
            }
            float fE = zgd.e(iArr, iArr2[i3], 0.7f);
            if (fE < f) {
                i2 = i3;
                f = fE;
            }
            i3++;
        }
        if (i2 >= 0) {
            return i2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] i(ul1 ul1Var) throws NotFoundException {
        int iL = ul1Var.l();
        int iJ = ul1Var.j(0);
        int[] iArr = new int[6];
        boolean z = false;
        int i = 0;
        int i2 = iJ;
        while (iJ < iL) {
            if (ul1Var.g(iJ) != z) {
                iArr[i] = iArr[i] + 1;
            } else {
                if (i == 5) {
                    int i3 = -1;
                    float f = 0.25f;
                    for (int i4 = 103; i4 <= 105; i4++) {
                        float fE = zgd.e(iArr, a[i4], 0.7f);
                        if (fE < f) {
                            i3 = i4;
                            f = fE;
                        }
                    }
                    if (i3 >= 0 && ul1Var.n(Math.max(0, i2 - ((iJ - i2) / 2)), i2, false)) {
                        return new int[]{i2, iJ, i3};
                    }
                    i2 += iArr[0] + iArr[1];
                    int i5 = i - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i5);
                    iArr[i5] = 0;
                    iArr[i] = 0;
                    i--;
                } else {
                    i++;
                }
                iArr[i] = 1;
                z = !z;
            }
            iJ++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c2 A[FALL_THROUGH, PHI: r20 r21
  0x00c2: PHI (r20v14 boolean) = 
  (r20v5 boolean)
  (r20v5 boolean)
  (r20v5 boolean)
  (r20v5 boolean)
  (r20v15 boolean)
  (r20v15 boolean)
  (r20v15 boolean)
  (r20v15 boolean)
 binds: [B:77:0x012a, B:85:0x0140, B:89:0x014c, B:88:0x0148, B:43:0x00bf, B:51:0x00d6, B:55:0x00e2, B:54:0x00de] A[DONT_GENERATE, DONT_INLINE]
  0x00c2: PHI (r21v10 int) = (r21v1 int), (r21v6 int), (r21v6 int), (r21v6 int), (r21v1 int), (r21v12 int), (r21v12 int), (r21v12 int) binds: [B:77:0x012a, B:85:0x0140, B:89:0x014c, B:88:0x0148, B:43:0x00bf, B:51:0x00d6, B:55:0x00e2, B:54:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f4 A[PHI: r20
  0x00f4: PHI (r20v11 boolean) = (r20v5 boolean), (r20v15 boolean) binds: [B:96:0x015d, B:60:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f8 A[PHI: r20
  0x00f8: PHI (r20v10 boolean) = (r20v5 boolean), (r20v5 boolean), (r20v15 boolean), (r20v15 boolean) binds: [B:95:0x015b, B:96:0x015d, B:59:0x00f0, B:60:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ff A[PHI: r20
  0x00ff: PHI (r20v9 boolean) = (r20v5 boolean), (r20v15 boolean) binds: [B:77:0x012a, B:43:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0105 A[PHI: r20
  0x0105: PHI (r20v8 boolean) = (r20v5 boolean), (r20v15 boolean) binds: [B:77:0x012a, B:43:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0109 A[PHI: r20
  0x0109: PHI (r20v7 boolean) = (r20v5 boolean), (r20v15 boolean) binds: [B:76:0x0128, B:42:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.oplus.aiunit.vision.zgd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m2h c(int i, ul1 ul1Var, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        char c;
        char c2;
        boolean z;
        boolean z2;
        boolean z3 = true;
        boolean z4 = false;
        boolean z5 = map != null && map.containsKey(DecodeHintType.ASSUME_GS1);
        int[] iArrI = i(ul1Var);
        int i2 = iArrI[2];
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(Byte.valueOf((byte) i2));
        switch (i2) {
            case 103:
                c = 'e';
                break;
            case 104:
                c = 'd';
                break;
            case 105:
                c = 'c';
                break;
            default:
                throw FormatException.getFormatInstance();
        }
        StringBuilder sb = new StringBuilder(20);
        int i3 = 6;
        int[] iArr = new int[6];
        char c3 = c;
        int i4 = iArrI[0];
        int i5 = iArrI[1];
        char c4 = c3;
        boolean z6 = true;
        int i6 = 0;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (!z8) {
            int iH = h(ul1Var, iArr, i5);
            arrayList.add(Byte.valueOf((byte) iH));
            if (iH != 106) {
                z6 = z3;
            }
            if (iH != 106) {
                i8++;
                i2 += i8 * iH;
            }
            int i10 = i5;
            for (int i11 = 0; i11 < i3; i11++) {
                i10 += iArr[i11];
            }
            switch (iH) {
                case 103:
                case 104:
                case 105:
                    throw FormatException.getFormatInstance();
                default:
                    switch (c4) {
                        case 'c':
                            c2 = 'd';
                            if (iH >= 100) {
                                if (iH != 106) {
                                    z6 = false;
                                }
                                if (iH != 106) {
                                    switch (iH) {
                                        case 100:
                                            c4 = 'd';
                                            break;
                                        case 101:
                                            z = false;
                                            c4 = 'e';
                                            break;
                                        case 102:
                                            if (sb.length() == 0) {
                                                i9 = 1;
                                            } else if (sb.length() == 1) {
                                                i9 = 2;
                                            }
                                            if (z5) {
                                                if (sb.length() == 0) {
                                                    sb.append("]C1");
                                                    break;
                                                } else {
                                                    sb.append((char) 29);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    z = false;
                                    z8 = true;
                                    break;
                                }
                            } else {
                                if (iH < 10) {
                                    sb.append('0');
                                }
                                sb.append(iH);
                            }
                            z = false;
                            break;
                        case 'd':
                            if (iH < 96) {
                                if (z4 == z7) {
                                    sb.append((char) (iH + 32));
                                } else {
                                    sb.append((char) (iH + Opcodes.IF_ICMPNE));
                                }
                                c2 = 'd';
                                z4 = false;
                                z = false;
                                break;
                            } else {
                                if (iH != 106) {
                                    z6 = false;
                                }
                                if (iH != 106) {
                                    switch (iH) {
                                        case 97:
                                            z2 = false;
                                            i9 = 4;
                                            break;
                                        case 98:
                                            z2 = true;
                                            c4 = 'e';
                                            break;
                                        case 99:
                                            z2 = false;
                                            c4 = 'c';
                                            break;
                                        case 100:
                                            if (z7 || !z4) {
                                                if (!z7 || !z4) {
                                                    z2 = false;
                                                    z4 = true;
                                                    break;
                                                } else {
                                                    z2 = false;
                                                    z4 = false;
                                                    z7 = false;
                                                    break;
                                                }
                                            }
                                            z2 = false;
                                            z4 = false;
                                            z7 = true;
                                            break;
                                        case 101:
                                            z2 = false;
                                            c4 = 'e';
                                            break;
                                        case 102:
                                            if (sb.length() == 0) {
                                                i9 = 1;
                                            } else if (sb.length() == 1) {
                                                i9 = 2;
                                            }
                                            if (z5) {
                                                if (sb.length() == 0) {
                                                    sb.append("]C1");
                                                } else {
                                                    sb.append((char) 29);
                                                }
                                            }
                                        default:
                                            z2 = false;
                                            break;
                                    }
                                } else {
                                    z2 = false;
                                    z8 = true;
                                }
                                z = z2;
                                c2 = 'd';
                                break;
                            }
                        case 'e':
                            if (iH >= 64) {
                                if (iH >= 96) {
                                    if (iH != 106) {
                                        z6 = false;
                                    }
                                    if (iH != 106) {
                                        switch (iH) {
                                            case 98:
                                                z2 = true;
                                                c4 = 'd';
                                                break;
                                            case 100:
                                                z2 = false;
                                                c4 = 'd';
                                                break;
                                            case 101:
                                                if (z7 || !z4) {
                                                    if (!z7 || !z4) {
                                                    }
                                                }
                                                z2 = false;
                                                z4 = false;
                                                z7 = true;
                                                break;
                                            case 102:
                                                if (sb.length() == 0) {
                                                    i9 = 1;
                                                } else if (sb.length() == 1) {
                                                    i9 = 2;
                                                }
                                                if (z5) {
                                                    if (sb.length() == 0) {
                                                        sb.append("]C1");
                                                    } else {
                                                        sb.append((char) 29);
                                                    }
                                                }
                                        }
                                    }
                                    z = z2;
                                    c2 = 'd';
                                    break;
                                } else if (z4 == z7) {
                                    sb.append((char) (iH - 64));
                                } else {
                                    sb.append((char) (iH + 64));
                                }
                            } else if (z4 == z7) {
                                sb.append((char) (iH + 32));
                            } else {
                                sb.append((char) (iH + Opcodes.IF_ICMPNE));
                            }
                            c2 = 'd';
                            z4 = false;
                            z = false;
                            break;
                        default:
                            c2 = 'd';
                            z = false;
                            break;
                    }
                    if (z9) {
                        c4 = c4 == 'e' ? c2 : 'e';
                    }
                    int i12 = i7;
                    i7 = iH;
                    i6 = i12;
                    i4 = i5;
                    z9 = z;
                    i5 = i10;
                    z3 = true;
                    i3 = 6;
            }
            while (!z8) {
            }
        }
        int i13 = i5 - i4;
        int iK = ul1Var.k(i5);
        if (!ul1Var.n(iK, Math.min(ul1Var.l(), ((iK - i4) / 2) + iK), false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        if ((i2 - (i8 * i6)) % 103 != i6) {
            throw ChecksumException.getChecksumInstance();
        }
        int length = sb.length();
        if (length == 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (length > 0 && z6) {
            if (c4 == 'c') {
                sb.delete(length - 2, length);
            } else {
                sb.delete(length - 1, length);
            }
        }
        float f = (iArrI[1] + iArrI[0]) / 2.0f;
        float f2 = i4 + (i13 / 2.0f);
        int size = arrayList.size();
        byte[] bArr = new byte[size];
        for (int i14 = 0; i14 < size; i14++) {
            bArr[i14] = ((Byte) arrayList.get(i14)).byteValue();
        }
        float f3 = i;
        m2h m2hVar = new m2h(sb.toString(), bArr, new v2h[]{new v2h(f, f3), new v2h(f2, f3)}, BarcodeFormat.CODE_128);
        m2hVar.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]C" + i9);
        return m2hVar;
    }
}
