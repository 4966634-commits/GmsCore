package com.oplus.aiunit.vision;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;

/* loaded from: classes9.dex */
public final class t4f {
    public Mode a;
    public ErrorCorrectionLevel b;
    public tbo c;
    public int d = -1;
    public n52 e;

    public static boolean b(int i) {
        return i >= 0 && i < 8;
    }

    public n52 a() {
        return this.e;
    }

    public void c(ErrorCorrectionLevel errorCorrectionLevel) {
        this.b = errorCorrectionLevel;
    }

    public void d(int i) {
        this.d = i;
    }

    public void e(n52 n52Var) {
        this.e = n52Var;
    }

    public void f(Mode mode) {
        this.a = mode;
    }

    public void g(tbo tboVar) {
        this.c = tboVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.a);
        sb.append("\n ecLevel: ");
        sb.append(this.b);
        sb.append("\n version: ");
        sb.append(this.c);
        sb.append("\n maskPattern: ");
        sb.append(this.d);
        if (this.e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.e);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
