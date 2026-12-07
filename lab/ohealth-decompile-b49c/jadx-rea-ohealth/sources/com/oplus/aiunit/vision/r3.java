package com.oplus.aiunit.vision;

import java.io.UnsupportedEncodingException;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class r3 extends p2 {
    public int e;
    public List f;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        String str;
        String strTrim;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 1, bArr2, 0, 4);
        int iC = o3q.C(bArr2);
        int i = 5;
        while (i < bArr.length) {
            byte[] bArr3 = new byte[4];
            System.arraycopy(bArr, i, bArr3, 0, 4);
            int iC2 = o3q.C(bArr3);
            byte b = bArr[i + 4];
            int iC3 = o3q.c(b);
            byte b2 = bArr[i + 5];
            int iC4 = o3q.c(b2);
            byte[] bArr4 = new byte[2];
            System.arraycopy(bArr, i + 6, bArr4, 0, 2);
            int iD = o3q.D(bArr4);
            int i2 = i + 8;
            if ((b ^ (b2 & 255)) == 255) {
                int i3 = i2 + iC3;
                if (i3 < bArr.length) {
                    byte[] bArr5 = new byte[iC3];
                    System.arraycopy(bArr, i2, bArr5, 0, iC3);
                    try {
                        strTrim = new String(bArr5, "UTF-8").trim();
                    } catch (UnsupportedEncodingException unused) {
                        strTrim = "";
                    }
                    s3 s3Var = new s3();
                    s3Var.e(iC2);
                    s3Var.d(iC3);
                    s3Var.c(iC4);
                    s3Var.a(iD);
                    s3Var.b(strTrim);
                    l(s3Var);
                    i = i3;
                } else {
                    str = "device log size Less than content len:" + iC3;
                }
            } else {
                str = "device log len and invertLen check err";
            }
            m5q.c(null, str, 1);
        }
        m(iC);
    }

    public void l(s3 s3Var) {
        this.f.add(s3Var);
    }

    public void m(int i) {
        this.e = i;
    }

    public String toString() {
        return "ATLogData{flag=" + this.e + ", logs=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
