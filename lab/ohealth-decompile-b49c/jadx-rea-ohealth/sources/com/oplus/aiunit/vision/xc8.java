package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public final class xc8 {
    public static final xc8 h = new xc8(4201, 4096, 1);
    public static final xc8 i = new xc8(AnalyticsListener.EVENT_RENDERER_READY_CHANGED, 1024, 1);
    public static final xc8 j;
    public static final xc8 k;
    public static final xc8 l;
    public static final xc8 m;
    public static final xc8 n;
    public static final xc8 o;
    public final int[] a;
    public final int[] b;
    public final yc8 c;
    public final yc8 d;
    public final int e;
    public final int f;
    public final int g;

    static {
        xc8 xc8Var = new xc8(67, 64, 1);
        j = xc8Var;
        k = new xc8(19, 16, 1);
        l = new xc8(285, 256, 0);
        xc8 xc8Var2 = new xc8(301, 256, 1);
        m = xc8Var2;
        n = xc8Var2;
        o = xc8Var;
    }

    public xc8(int i2, int i3, int i4) {
        this.f = i2;
        this.e = i3;
        this.g = i4;
        this.a = new int[i3];
        this.b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.a[i6] = i5;
            i5 *= 2;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.b[this.a[i7]] = i7;
        }
        this.c = new yc8(this, new int[]{0});
        this.d = new yc8(this, new int[]{1});
    }

    public static int a(int i2, int i3) {
        return i2 ^ i3;
    }

    public yc8 b(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
        if (i3 == 0) {
            return this.c;
        }
        int[] iArr = new int[i2 + 1];
        iArr[0] = i3;
        return new yc8(this, iArr);
    }

    public int c(int i2) {
        return this.a[i2];
    }

    public int d() {
        return this.g;
    }

    public yc8 e() {
        return this.d;
    }

    public int f() {
        return this.e;
    }

    public yc8 g() {
        return this.c;
    }

    public int h(int i2) {
        if (i2 != 0) {
            return this.a[(this.e - this.b[i2]) - 1];
        }
        throw new ArithmeticException();
    }

    public int i(int i2) {
        if (i2 != 0) {
            return this.b[i2];
        }
        throw new IllegalArgumentException();
    }

    public int j(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.a;
        int[] iArr2 = this.b;
        return iArr[(iArr2[i2] + iArr2[i3]) % (this.e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f) + AbstractJsonLexerKt.COMMA + this.e + ')';
    }
}
