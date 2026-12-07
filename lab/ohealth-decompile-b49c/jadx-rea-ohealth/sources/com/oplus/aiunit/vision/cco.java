package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class cco {
    public final int a;
    public final int b;
    public final boolean c;
    public final int d;
    public int e;
    public String f;
    public int g;
    public final int h;

    public cco(int i, int i2, String str) {
        this(i, i2, str, 0);
    }

    public static cco a() {
        return new cco(256, 3, "a_binormal");
    }

    public static cco b(int i) {
        return new cco(64, 2, "a_boneWeight" + i, i);
    }

    public static cco c() {
        return new cco(4, 4, 5121, true, "a_color");
    }

    public static cco d() {
        return new cco(2, 4, 5126, false, "a_color");
    }

    public static cco e() {
        return new cco(8, 3, "a_normal");
    }

    public static cco f() {
        return new cco(1, 3, "a_position");
    }

    public static cco g() {
        return new cco(128, 3, "a_tangent");
    }

    public static cco h(int i) {
        return new cco(16, 2, "a_texCoord" + i, i);
    }

    public boolean equals(Object obj) {
        if (obj instanceof cco) {
            return i((cco) obj);
        }
        return false;
    }

    public int hashCode() {
        return (((j() * 541) + this.b) * 541) + this.f.hashCode();
    }

    public boolean i(cco ccoVar) {
        return ccoVar != null && this.a == ccoVar.a && this.b == ccoVar.b && this.d == ccoVar.d && this.c == ccoVar.c && this.f.equals(ccoVar.f) && this.g == ccoVar.g;
    }

    public int j() {
        return (this.h << 8) + (this.g & 255);
    }

    public int k() {
        int i = this.d;
        if (i != 5132) {
            switch (i) {
                case 5120:
                case 5121:
                    return this.b;
                case 5122:
                case 5123:
                    return this.b * 2;
                case 5124:
                case 5125:
                case 5126:
                    break;
                default:
                    return 0;
            }
        }
        return this.b * 4;
    }

    public cco(int i, int i2, String str, int i3) {
        this(i, i2, i == 4 ? 5121 : 5126, i == 4, str, i3);
    }

    public cco(int i, int i2, int i3, boolean z, String str) {
        this(i, i2, i3, z, str, 0);
    }

    public cco(int i, int i2, int i3, boolean z, String str, int i4) {
        this.a = i;
        this.b = i2;
        this.d = i3;
        this.c = z;
        this.f = str;
        this.g = i4;
        this.h = Integer.numberOfTrailingZeros(i);
    }
}
