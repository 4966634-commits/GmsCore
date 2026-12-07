package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class fr7 {
    public final int a;
    public final int[] b;
    public final v2h[] c;

    public fr7(int i, int[] iArr, int i2, int i3, int i4) {
        this.a = i;
        this.b = iArr;
        float f = i2;
        float f2 = i4;
        this.c = new v2h[]{new v2h(f, f2), new v2h(i3, f2)};
    }

    public v2h[] a() {
        return this.c;
    }

    public int[] b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof fr7) && this.a == ((fr7) obj).a;
    }

    public int hashCode() {
        return this.a;
    }
}
