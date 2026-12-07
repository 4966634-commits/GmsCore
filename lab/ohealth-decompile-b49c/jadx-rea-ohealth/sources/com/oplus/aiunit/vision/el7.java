package com.oplus.aiunit.vision;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes9.dex */
public class el7 extends fl7 {
    public int a;
    public int b;
    public int c;

    public el7() {
        this.a = 255;
        this.b = 0;
    }

    @Override // com.oplus.aiunit.vision.fl7
    public int a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public void c(OutputStream outputStream) throws IOException {
        try {
            outputStream.write(this.a);
            outputStream.write(this.b);
            outputStream.write(this.c);
        } catch (IOException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof el7)) {
            return false;
        }
        el7 el7Var = (el7) obj;
        return this.a == el7Var.a && this.b == el7Var.b && this.c == el7Var.c;
    }

    public int hashCode() {
        return ((((47 + new Integer(this.a).hashCode()) * 31) + new Integer(this.b).hashCode()) * 19) + new Integer(this.c).hashCode();
    }

    public el7(yk7 yk7Var) {
        this.a = yk7Var.w();
        this.b = yk7Var.k();
        this.c = yk7Var.n();
    }
}
