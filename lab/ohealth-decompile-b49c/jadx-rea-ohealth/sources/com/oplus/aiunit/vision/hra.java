package com.oplus.aiunit.vision;

import java.io.UnsupportedEncodingException;

/* loaded from: classes9.dex */
public class hra {
    public static f52 a(f52 f52Var) {
        if (!"UTF-8".equals(f52Var.g())) {
            return f52Var;
        }
        byte[] bArr = new byte[8];
        f52 f52Var2 = new f52((f52Var.h() * 4) / 3);
        int i = 0;
        char c = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < f52Var.h()) {
            int iD = f52Var.d(i);
            if (c == 11) {
                if (i2 <= 0 || (iD & 192) != 128) {
                    f52Var2.b(b(bArr[0]));
                    i -= i3;
                } else {
                    int i4 = i3 + 1;
                    bArr[i3] = (byte) iD;
                    i2--;
                    if (i2 == 0) {
                        f52Var2.c(bArr, 0, i4);
                    } else {
                        i3 = i4;
                    }
                }
                c = 0;
                i3 = 0;
            } else if (iD < 127) {
                f52Var2.a((byte) iD);
            } else if (iD >= 192) {
                i2 = -1;
                for (int i5 = iD; i2 < 8 && (i5 & 128) == 128; i5 <<= 1) {
                    i2++;
                }
                bArr[i3] = (byte) iD;
                i3++;
                c = 11;
            } else {
                f52Var2.b(b((byte) iD));
            }
            i++;
        }
        if (c == 11) {
            for (int i6 = 0; i6 < i3; i6++) {
                f52Var2.b(b(bArr[i6]));
            }
        }
        return f52Var2;
    }

    public static byte[] b(byte b) {
        int i = b & 255;
        if (i >= 128) {
            try {
                return (i == 129 || i == 141 || i == 143 || i == 144 || i == 157) ? new byte[]{32} : new String(new byte[]{b}, "cp1252").getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return new byte[]{b};
    }
}
