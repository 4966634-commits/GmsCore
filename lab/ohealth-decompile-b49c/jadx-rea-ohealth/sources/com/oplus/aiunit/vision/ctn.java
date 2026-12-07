package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes12.dex */
public final class ctn {
    public static final ctn[] d = {new ctn("", 0, ""), new ctn("", 0, " "), new ctn(" ", 0, " "), new ctn("", 12, ""), new ctn("", 10, " "), new ctn("", 0, " the "), new ctn(" ", 0, ""), new ctn("s ", 0, " "), new ctn("", 0, " of "), new ctn("", 10, ""), new ctn("", 0, " and "), new ctn("", 13, ""), new ctn("", 1, ""), new ctn(Consistents.SPLIT_DOS, 0, " "), new ctn("", 0, Consistents.SPLIT_DOS), new ctn(" ", 10, " "), new ctn("", 0, " in "), new ctn("", 0, " to "), new ctn("e ", 0, " "), new ctn("", 0, "\""), new ctn("", 0, "."), new ctn("", 0, "\">"), new ctn("", 0, "\n"), new ctn("", 3, ""), new ctn("", 0, "]"), new ctn("", 0, " for "), new ctn("", 14, ""), new ctn("", 2, ""), new ctn("", 0, " a "), new ctn("", 0, " that "), new ctn(" ", 10, ""), new ctn("", 0, ". "), new ctn(".", 0, ""), new ctn(" ", 0, Consistents.SPLIT_DOS), new ctn("", 15, ""), new ctn("", 0, " with "), new ctn("", 0, "'"), new ctn("", 0, " from "), new ctn("", 0, " by "), new ctn("", 16, ""), new ctn("", 17, ""), new ctn(" the ", 0, ""), new ctn("", 4, ""), new ctn("", 0, ". The "), new ctn("", 11, ""), new ctn("", 0, " on "), new ctn("", 0, " as "), new ctn("", 0, " is "), new ctn("", 7, ""), new ctn("", 1, "ing "), new ctn("", 0, "\n\t"), new ctn("", 0, ":"), new ctn(" ", 0, ". "), new ctn("", 0, "ed "), new ctn("", 20, ""), new ctn("", 18, ""), new ctn("", 6, ""), new ctn("", 0, "("), new ctn("", 10, Consistents.SPLIT_DOS), new ctn("", 8, ""), new ctn("", 0, " at "), new ctn("", 0, "ly "), new ctn(" the ", 0, " of "), new ctn("", 5, ""), new ctn("", 9, ""), new ctn(" ", 10, Consistents.SPLIT_DOS), new ctn("", 10, "\""), new ctn(".", 0, "("), new ctn("", 11, " "), new ctn("", 10, "\">"), new ctn("", 0, "=\""), new ctn(" ", 0, "."), new ctn(".com/", 0, ""), new ctn(" the ", 0, " of the "), new ctn("", 10, "'"), new ctn("", 0, ". This "), new ctn("", 0, Consistents.CONTACT_DOS), new ctn(".", 0, " "), new ctn("", 10, "("), new ctn("", 10, "."), new ctn("", 0, " not "), new ctn(" ", 0, "=\""), new ctn("", 0, "er "), new ctn(" ", 11, " "), new ctn("", 0, "al "), new ctn(" ", 11, ""), new ctn("", 0, "='"), new ctn("", 11, "\""), new ctn("", 10, ". "), new ctn(" ", 0, "("), new ctn("", 0, "ful "), new ctn(" ", 10, ". "), new ctn("", 0, "ive "), new ctn("", 0, "less "), new ctn("", 11, "'"), new ctn("", 0, "est "), new ctn(" ", 10, "."), new ctn("", 11, "\">"), new ctn(" ", 0, "='"), new ctn("", 10, Consistents.CONTACT_DOS), new ctn("", 0, "ize "), new ctn("", 11, "."), new ctn("Â ", 0, ""), new ctn(" ", 0, Consistents.CONTACT_DOS), new ctn("", 10, "=\""), new ctn("", 11, "=\""), new ctn("", 0, "ous "), new ctn("", 11, Consistents.SPLIT_DOS), new ctn("", 10, "='"), new ctn(" ", 10, Consistents.CONTACT_DOS), new ctn(" ", 11, "=\""), new ctn(" ", 11, Consistents.SPLIT_DOS), new ctn("", 11, Consistents.CONTACT_DOS), new ctn("", 11, "("), new ctn("", 11, ". "), new ctn(" ", 11, "."), new ctn("", 11, "='"), new ctn(" ", 11, ". "), new ctn(" ", 10, "=\""), new ctn(" ", 11, "='"), new ctn(" ", 10, "='")};
    public final byte[] a;
    public final int b;
    public final byte[] c;

    public ctn(String str, int i, String str2) {
        this.a = a(str);
        this.b = i;
        this.c = a(str2);
    }

    public static byte[] a(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) str.charAt(i);
        }
        return bArr;
    }

    public static int b(byte[] bArr, int i, byte[] bArr2, int i2, int i3, ctn ctnVar) {
        int i4 = i;
        for (byte b : ctnVar.a) {
            bArr[i4] = b;
            i4++;
        }
        int i5 = ctnVar.b;
        int iA = tup.a(i5);
        if (iA > i3) {
            iA = i3;
        }
        int i6 = i2 + iA;
        int iB = (i3 - iA) - tup.b(i5);
        int i7 = iB;
        while (i7 > 0) {
            bArr[i4] = bArr2[i6];
            i7--;
            i4++;
            i6++;
        }
        if (i5 == 11 || i5 == 10) {
            int i8 = i4 - iB;
            if (i5 == 10) {
                iB = 1;
            }
            while (iB > 0) {
                byte b2 = bArr[i8];
                int i9 = b2 & 255;
                if (i9 < 192) {
                    if (i9 >= 97 && i9 <= 122) {
                        bArr[i8] = (byte) (b2 ^ 32);
                    }
                    i8++;
                    iB--;
                } else if (i9 < 224) {
                    int i10 = i8 + 1;
                    bArr[i10] = (byte) (bArr[i10] ^ 32);
                    i8 += 2;
                    iB -= 2;
                } else {
                    int i11 = i8 + 2;
                    bArr[i11] = (byte) (bArr[i11] ^ 5);
                    i8 += 3;
                    iB -= 3;
                }
            }
        }
        for (byte b3 : ctnVar.c) {
            bArr[i4] = b3;
            i4++;
        }
        return i4 - i;
    }
}
