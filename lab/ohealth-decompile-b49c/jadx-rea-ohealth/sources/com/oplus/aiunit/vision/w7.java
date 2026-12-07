package com.oplus.aiunit.vision;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;

/* loaded from: classes9.dex */
public abstract class w7 {
    public final ul1 a;
    public final kc8 b;

    public w7(ul1 ul1Var) {
        this.a = ul1Var;
        this.b = new kc8(ul1Var);
    }

    public static w7 a(ul1 ul1Var) {
        if (ul1Var.g(1)) {
            return new b1(ul1Var);
        }
        if (!ul1Var.g(2)) {
            return new if0(ul1Var);
        }
        int iG = kc8.g(ul1Var, 1, 4);
        if (iG == 4) {
            return new v0(ul1Var);
        }
        if (iG == 5) {
            return new w0(ul1Var);
        }
        int iG2 = kc8.g(ul1Var, 1, 5);
        if (iG2 == 12) {
            return new x0(ul1Var);
        }
        if (iG2 == 13) {
            return new y0(ul1Var);
        }
        switch (kc8.g(ul1Var, 1, 7)) {
            case 56:
                return new z0(ul1Var, "310", "11");
            case 57:
                return new z0(ul1Var, "320", "11");
            case 58:
                return new z0(ul1Var, "310", "13");
            case 59:
                return new z0(ul1Var, "320", "13");
            case 60:
                return new z0(ul1Var, "310", "15");
            case 61:
                return new z0(ul1Var, "320", "15");
            case 62:
                return new z0(ul1Var, "310", "17");
            case 63:
                return new z0(ul1Var, "320", "17");
            default:
                throw new IllegalStateException("unknown decoder: " + ul1Var);
        }
    }

    public final kc8 b() {
        return this.b;
    }

    public final ul1 c() {
        return this.a;
    }

    public abstract String d() throws NotFoundException, FormatException;
}
