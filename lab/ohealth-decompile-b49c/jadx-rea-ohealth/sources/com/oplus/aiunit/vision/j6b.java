package com.oplus.aiunit.vision;

/* loaded from: classes.dex */
public abstract class j6b {
    public final int a;
    public final int b;

    public j6b(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.b;
    }

    public abstract byte[] b();

    public abstract byte[] c(int i, byte[] bArr);

    public final int d() {
        return this.a;
    }

    public j6b e() {
        return new ega(this);
    }

    public boolean f() {
        return false;
    }

    public j6b g() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        int i = this.a;
        byte[] bArrC = new byte[i];
        StringBuilder sb = new StringBuilder(this.b * (i + 1));
        for (int i2 = 0; i2 < this.b; i2++) {
            bArrC = c(i2, bArrC);
            for (int i3 = 0; i3 < this.a; i3++) {
                int i4 = bArrC[i3] & 255;
                sb.append(i4 < 64 ? '#' : i4 < 128 ? '+' : i4 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
