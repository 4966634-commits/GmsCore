package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class ff3 {
    public static final ff3 A;
    public static final ff3 B;
    public static final ff3 C;
    public static final ff3 D;
    public static final ff3 E;
    public static final ff3 F;
    public static final ff3 G;
    public static final ff3 H;
    public static final ff3 I;
    public static final ff3 J;
    public static final ff3 K;
    public static final ff3 L;
    public static final ff3 M;
    public static final ff3 N;
    public static final ff3 e;
    public static final ff3 f;
    public static final ff3 g;
    public static final ff3 h;
    public static final ff3 i;
    public static final float j;
    public static final ff3 k;
    public static final ff3 l;
    public static final ff3 m;
    public static final ff3 n;
    public static final ff3 o;
    public static final ff3 p;
    public static final ff3 q;
    public static final ff3 r;
    public static final ff3 s;
    public static final ff3 t;
    public static final ff3 u;
    public static final ff3 v;
    public static final ff3 w;
    public static final ff3 x;
    public static final ff3 y;
    public static final ff3 z;
    public float a;
    public float b;
    public float c;
    public float d;

    static {
        ff3 ff3Var = new ff3(1.0f, 1.0f, 1.0f, 1.0f);
        e = ff3Var;
        f = new ff3(-1077952513);
        g = new ff3(2139062271);
        h = new ff3(1061109759);
        i = new ff3(0.0f, 0.0f, 0.0f, 1.0f);
        j = ff3Var.f();
        k = new ff3(0.0f, 0.0f, 0.0f, 0.0f);
        l = new ff3(1.0f, 1.0f, 1.0f, 0.0f);
        m = new ff3(0.0f, 0.0f, 1.0f, 1.0f);
        n = new ff3(0.0f, 0.0f, 0.5f, 1.0f);
        o = new ff3(1097458175);
        p = new ff3(1887473919);
        q = new ff3(-2016482305);
        r = new ff3(0.0f, 1.0f, 1.0f, 1.0f);
        s = new ff3(0.0f, 0.5f, 0.5f, 1.0f);
        t = new ff3(16711935);
        u = new ff3(2147418367);
        v = new ff3(852308735);
        w = new ff3(579543807);
        x = new ff3(1804477439);
        y = new ff3(-65281);
        z = new ff3(-2686721);
        A = new ff3(-626712321);
        B = new ff3(-5963521);
        C = new ff3(-1958407169);
        D = new ff3(-759919361);
        E = new ff3(-1306385665);
        F = new ff3(-16776961);
        G = new ff3(-13361921);
        H = new ff3(-8433409);
        I = new ff3(-92245249);
        J = new ff3(-9849601);
        K = new ff3(1.0f, 0.0f, 1.0f, 1.0f);
        L = new ff3(-1608453889);
        M = new ff3(-293409025);
        N = new ff3(-1339006721);
    }

    public ff3() {
    }

    public static int b(float f2, float f3, float f4, float f5) {
        return (((int) (f2 * 255.0f)) << 24) | (((int) (f3 * 255.0f)) << 16) | (((int) (f4 * 255.0f)) << 8) | ((int) (f5 * 255.0f));
    }

    public static void c(ff3 ff3Var, int i2) {
        ff3Var.a = (((-16777216) & i2) >>> 24) / 255.0f;
        ff3Var.b = ((16711680 & i2) >>> 16) / 255.0f;
        ff3Var.c = ((65280 & i2) >>> 8) / 255.0f;
        ff3Var.d = (i2 & 255) / 255.0f;
    }

    public static ff3 h(String str) {
        return i(str, new ff3());
    }

    public static ff3 i(String str, ff3 ff3Var) {
        if (str.charAt(0) == '#') {
            str = str.substring(1);
        }
        ff3Var.a = Integer.parseInt(str.substring(0, 2), 16) / 255.0f;
        ff3Var.b = Integer.parseInt(str.substring(2, 4), 16) / 255.0f;
        ff3Var.c = Integer.parseInt(str.substring(4, 6), 16) / 255.0f;
        ff3Var.d = str.length() != 8 ? 1.0f : Integer.parseInt(str.substring(6, 8), 16) / 255.0f;
        return ff3Var;
    }

    public ff3 a() {
        float f2 = this.a;
        if (f2 < 0.0f) {
            this.a = 0.0f;
        } else if (f2 > 1.0f) {
            this.a = 1.0f;
        }
        float f3 = this.b;
        if (f3 < 0.0f) {
            this.b = 0.0f;
        } else if (f3 > 1.0f) {
            this.b = 1.0f;
        }
        float f4 = this.c;
        if (f4 < 0.0f) {
            this.c = 0.0f;
        } else if (f4 > 1.0f) {
            this.c = 1.0f;
        }
        float f5 = this.d;
        if (f5 < 0.0f) {
            this.d = 0.0f;
            return this;
        }
        if (f5 > 1.0f) {
            this.d = 1.0f;
        }
        return this;
    }

    public ff3 d(float f2, float f3, float f4, float f5) {
        this.a = f2;
        this.b = f3;
        this.c = f4;
        this.d = f5;
        return a();
    }

    public ff3 e(ff3 ff3Var) {
        this.a = ff3Var.a;
        this.b = ff3Var.b;
        this.c = ff3Var.c;
        this.d = ff3Var.d;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && g() == ((ff3) obj).g();
    }

    public float f() {
        return g3d.c(((int) (this.a * 255.0f)) | (((int) (this.d * 255.0f)) << 24) | (((int) (this.c * 255.0f)) << 16) | (((int) (this.b * 255.0f)) << 8));
    }

    public int g() {
        return ((int) (this.a * 255.0f)) | (((int) (this.d * 255.0f)) << 24) | (((int) (this.c * 255.0f)) << 16) | (((int) (this.b * 255.0f)) << 8);
    }

    public int hashCode() {
        float f2 = this.a;
        int iA = (f2 != 0.0f ? g3d.a(f2) : 0) * 31;
        float f3 = this.b;
        int iA2 = (iA + (f3 != 0.0f ? g3d.a(f3) : 0)) * 31;
        float f4 = this.c;
        int iA3 = (iA2 + (f4 != 0.0f ? g3d.a(f4) : 0)) * 31;
        float f5 = this.d;
        return iA3 + (f5 != 0.0f ? g3d.a(f5) : 0);
    }

    public String toString() {
        String hexString = Integer.toHexString(((int) (this.d * 255.0f)) | (((int) (this.a * 255.0f)) << 24) | (((int) (this.b * 255.0f)) << 16) | (((int) (this.c * 255.0f)) << 8));
        while (hexString.length() < 8) {
            hexString = "0" + hexString;
        }
        return hexString;
    }

    public ff3(int i2) {
        c(this, i2);
    }

    public ff3(float f2, float f3, float f4, float f5) {
        this.a = f2;
        this.b = f3;
        this.c = f4;
        this.d = f5;
        a();
    }

    public ff3(ff3 ff3Var) {
        e(ff3Var);
    }
}
