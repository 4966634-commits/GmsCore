package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes2.dex */
public class ipl {
    public static String a(String str) {
        int length = str.length();
        byte[] bytes = str.getBytes();
        int[] iArr = new int[length];
        String str2 = "";
        for (int i = 0; i < length; i++) {
            iArr[i] = bytes[i] ^ 17;
            str2 = str2 + iArr[i] + Consistents.CONTACT_DOS;
        }
        return str2;
    }

    public static String b(int[]... iArr) {
        int length = iArr.length;
        int length2 = 0;
        for (int[] iArr2 : iArr) {
            length2 += iArr2.length;
        }
        byte[] bArr = new byte[length2];
        int length3 = 0;
        for (int i = 0; i < length; i++) {
            System.arraycopy(c(iArr[i]), 0, bArr, length3, iArr[i].length);
            length3 += iArr[i].length;
        }
        return new String(bArr);
    }

    public static byte[] c(int[] iArr) {
        int length = iArr.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (iArr[i] ^ 17);
        }
        return bArr;
    }
}
