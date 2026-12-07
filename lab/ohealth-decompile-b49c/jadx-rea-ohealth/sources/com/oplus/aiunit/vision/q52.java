package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class q52 {
    public static final byte[] c;
    public static final q52 d;
    public final byte[] a;
    public volatile int b = 0;

    static {
        byte[] bArr = new byte[0];
        c = bArr;
        d = new q52(bArr);
    }

    public q52(byte[] bArr) {
        this.a = bArr;
    }

    public static boolean a(q52 q52Var, q52 q52Var2, boolean z) {
        int length = q52Var.a.length;
        if (length != q52Var2.a.length) {
            return false;
        }
        if (z) {
            int i = q52Var.b;
            int i2 = q52Var2.b;
            if (i != 0 && i2 != 0 && i != i2) {
                return false;
            }
        }
        byte[] bArr = q52Var.a;
        byte[] bArr2 = q52Var2.a;
        for (int i3 = 0; i3 < length; i3++) {
            if (bArr[i3] != bArr2[i3]) {
                return false;
            }
        }
        return true;
    }

    public int b() {
        return this.a.length;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof q52) && a(this, (q52) obj, false);
        }
        return true;
    }

    public int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        byte[] bArr = this.a;
        int length = bArr.length;
        for (byte b : bArr) {
            length = (length * 31) + b;
        }
        if (length == 0) {
            length = 1;
        }
        this.b = length;
        return length;
    }

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(b()));
    }
}
