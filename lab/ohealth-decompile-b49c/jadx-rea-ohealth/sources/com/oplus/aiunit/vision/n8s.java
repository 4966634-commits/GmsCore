package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class n8s extends v6s {
    public static int c(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            return u7s.a(i);
        }
        if (i2 == 1) {
            return u7s.h(i, m6s.a(bArr, j));
        }
        if (i2 == 2) {
            return u7s.d(i, m6s.a(bArr, j), m6s.a(bArr, j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0061, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0094, code lost:
    
        return -1;
     */
    @Override // com.oplus.aiunit.vision.v6s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(int i, byte[] bArr, int i2, int i3) {
        int i4;
        long j;
        if ((i2 | i3 | (bArr.length - i3)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        long j2 = i2;
        int i5 = (int) (i3 - j2);
        byte b = 0;
        long j3 = 1;
        if (i5 >= 16) {
            long j4 = j2;
            i4 = 0;
            while (true) {
                if (i4 >= i5) {
                    i4 = i5;
                    break;
                }
                long j5 = j4 + 1;
                if (m6s.a(bArr, j4) < 0) {
                    break;
                }
                i4++;
                j4 = j5;
            }
        } else {
            i4 = 0;
        }
        int i6 = i5 - i4;
        long j6 = j2 + i4;
        while (true) {
            byte bA = b;
            while (true) {
                if (i6 <= 0) {
                    break;
                }
                long j7 = j6 + j3;
                bA = m6s.a(bArr, j6);
                if (bA < 0) {
                    j6 = j7;
                    break;
                }
                i6--;
                j6 = j7;
            }
            if (i6 == 0) {
                return b;
            }
            int i7 = i6 - 1;
            if (bA >= -32) {
                if (bA >= -16) {
                    j = j3;
                    if (i7 >= 3) {
                        i6 -= 4;
                        long j8 = j6 + j;
                        byte bA2 = m6s.a(bArr, j6);
                        if (bA2 <= -65 && (((bA << 28) + (bA2 + 112)) >> 30) == 0) {
                            long j9 = 2 + j6;
                            if (m6s.a(bArr, j8) > -65) {
                                break;
                            }
                            j6 += 3;
                            if (m6s.a(bArr, j9) > -65) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        return c(bArr, bA, j6, i7);
                    }
                } else {
                    if (i7 < 2) {
                        return c(bArr, bA, j6, i7);
                    }
                    i6 -= 3;
                    j = j3;
                    long j10 = j6 + j;
                    byte bA3 = m6s.a(bArr, j6);
                    if (bA3 > -65 || ((bA == -32 && bA3 < -96) || (bA == -19 && bA3 >= -96))) {
                        break;
                    }
                    j6 += 2;
                    if (m6s.a(bArr, j10) > -65) {
                        break;
                    }
                }
            } else if (i7 != 0) {
                i6 -= 2;
                if (bA < -62) {
                    break;
                }
                long j11 = j6 + j3;
                if (m6s.a(bArr, j6) > -65) {
                    break;
                }
                j = j3;
                j6 = j11;
            } else {
                return bA;
            }
            j3 = j;
            b = 0;
        }
        return -1;
    }
}
