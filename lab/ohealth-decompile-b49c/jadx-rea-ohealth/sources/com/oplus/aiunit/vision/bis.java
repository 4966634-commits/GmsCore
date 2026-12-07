package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzhx;
import com.google.android.gms.internal.measurement.zzir;
import com.google.android.gms.internal.measurement.zzjt;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class bis {
    public static final bis f = new bis(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;

    public bis() {
        this(0, new int[8], new Object[8], true);
    }

    public static bis c(bis bisVar, bis bisVar2) {
        int i = bisVar.a + bisVar2.a;
        int[] iArrCopyOf = Arrays.copyOf(bisVar.b, i);
        System.arraycopy(bisVar2.b, 0, iArrCopyOf, bisVar.a, bisVar2.a);
        Object[] objArrCopyOf = Arrays.copyOf(bisVar.c, i);
        System.arraycopy(bisVar2.c, 0, objArrCopyOf, bisVar.a, bisVar2.a);
        return new bis(i, iArrCopyOf, objArrCopyOf, true);
    }

    public static void f(int i, Object obj, kks kksVar) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            kksVar.g(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 1) {
            kksVar.l(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 2) {
            kksVar.H(i2, (zzhx) obj);
            return;
        }
        if (i3 != 3) {
            if (i3 != 5) {
                throw new RuntimeException(zzjt.zza());
            }
            kksVar.zzb(i2, ((Integer) obj).intValue());
        } else if (kksVar.zza() == 1) {
            kksVar.zzb(i2);
            ((bis) obj).j(kksVar);
            kksVar.zza(i2);
        } else {
            kksVar.zza(i2);
            ((bis) obj).j(kksVar);
            kksVar.zzb(i2);
        }
    }

    public static bis k() {
        return f;
    }

    public static bis l() {
        return new bis();
    }

    public final int a() {
        int iI0;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iI0 = zzir.i0(i5, ((Long) this.c[i3]).longValue());
            } else if (i6 == 1) {
                iI0 = zzir.i(i5, ((Long) this.c[i3]).longValue());
            } else if (i6 == 2) {
                iI0 = zzir.j(i5, (zzhx) this.c[i3]);
            } else if (i6 == 3) {
                iI0 = (zzir.k0(i5) << 1) + ((bis) this.c[i3]).a();
            } else {
                if (i6 != 5) {
                    throw new IllegalStateException(zzjt.zza());
                }
                iI0 = zzir.A(i5, ((Integer) this.c[i3]).intValue());
            }
            i2 += iI0;
        }
        this.d = i2;
        return i2;
    }

    public final bis b(bis bisVar) {
        if (bisVar.equals(f)) {
            return this;
        }
        n();
        int i = this.a + bisVar.a;
        d(i);
        System.arraycopy(bisVar.b, 0, this.b, this.a, bisVar.a);
        System.arraycopy(bisVar.c, 0, this.c, this.a, bisVar.a);
        this.a = i;
        return this;
    }

    public final void d(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public final void e(int i, Object obj) {
        n();
        d(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof bis)) {
            return false;
        }
        bis bisVar = (bis) obj;
        int i = this.a;
        if (i == bisVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = bisVar.b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.c;
                    Object[] objArr2 = bisVar.c;
                    int i3 = this.a;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final void g(kks kksVar) throws IOException {
        if (kksVar.zza() == 2) {
            for (int i = this.a - 1; i >= 0; i--) {
                kksVar.i(this.b[i] >>> 3, this.c[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            kksVar.i(this.b[i2] >>> 3, this.c[i2]);
        }
    }

    public final void h(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            com.google.android.gms.internal.measurement.w1.d(sb, i, String.valueOf(this.b[i2] >>> 3), this.c[i2]);
        }
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final int i() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iC = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            iC += zzir.C(this.b[i2] >>> 3, (zzhx) this.c[i2]);
        }
        this.d = iC;
        return iC;
    }

    public final void j(kks kksVar) throws IOException {
        if (this.a == 0) {
            return;
        }
        if (kksVar.zza() == 1) {
            for (int i = 0; i < this.a; i++) {
                f(this.b[i], this.c[i], kksVar);
            }
            return;
        }
        for (int i2 = this.a - 1; i2 >= 0; i2--) {
            f(this.b[i2], this.c[i2], kksVar);
        }
    }

    public final void m() {
        if (this.e) {
            this.e = false;
        }
    }

    public final void n() {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
    }

    public bis(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }
}
