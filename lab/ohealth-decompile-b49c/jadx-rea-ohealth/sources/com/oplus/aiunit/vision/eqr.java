package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeq;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class eqr {
    public static final eqr f = new eqr(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;

    public eqr(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static eqr c() {
        return f;
    }

    public static eqr e(eqr eqrVar, eqr eqrVar2) {
        int i = eqrVar.a + eqrVar2.a;
        int[] iArrCopyOf = Arrays.copyOf(eqrVar.b, i);
        System.arraycopy(eqrVar2.b, 0, iArrCopyOf, eqrVar.a, eqrVar2.a);
        Object[] objArrCopyOf = Arrays.copyOf(eqrVar.c, i);
        System.arraycopy(eqrVar2.c, 0, objArrCopyOf, eqrVar.a, eqrVar2.a);
        return new eqr(i, iArrCopyOf, objArrCopyOf, true);
    }

    public static eqr f() {
        return new eqr(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iA;
        int iB;
        int iA2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.c[i3]).getClass();
                    iA2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    zzdf zzdfVar = (zzdf) this.c[i3];
                    int iA3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(i7);
                    int iZzd = zzdfVar.zzd();
                    iA2 = iA3 + com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(iZzd) + iZzd;
                } else if (i6 == 3) {
                    int iA4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(i5 << 3);
                    iA = iA4 + iA4;
                    iB = ((eqr) this.c[i3]).a();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(new zzeq("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.c[i3]).getClass();
                    iA2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(i5 << 3) + 4;
                }
                i2 += iA2;
            } else {
                int i8 = i5 << 3;
                long jLongValue = ((Long) this.c[i3]).longValue();
                iA = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(i8);
                iB = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(jLongValue);
            }
            iA2 = iA + iB;
            i2 += iA2;
        }
        this.d = i2;
        return i2;
    }

    public final int b() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2] >>> 3;
            zzdf zzdfVar = (zzdf) this.c[i2];
            int iA2 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(8);
            int iA3 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(16) + com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(i3);
            int iA4 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(24);
            int iZzd = zzdfVar.zzd();
            iA += iA2 + iA2 + iA3 + iA4 + com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(iZzd) + iZzd;
        }
        this.d = iA;
        return iA;
    }

    public final eqr d(eqr eqrVar) {
        if (eqrVar.equals(f)) {
            return this;
        }
        g();
        int i = this.a + eqrVar.a;
        m(i);
        System.arraycopy(eqrVar.b, 0, this.b, this.a, eqrVar.a);
        System.arraycopy(eqrVar.c, 0, this.c, this.a, eqrVar.a);
        this.a = i;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof eqr)) {
            return false;
        }
        eqr eqrVar = (eqr) obj;
        int i = this.a;
        if (i == eqrVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = eqrVar.b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.c;
                    Object[] objArr2 = eqrVar.c;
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

    public final void g() {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.e) {
            this.e = false;
        }
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final void i(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.r.b(sb, i, String.valueOf(this.b[i2] >>> 3), this.c[i2]);
        }
    }

    public final void j(int i, Object obj) {
        g();
        m(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void k(qtr qtrVar) throws IOException {
        for (int i = 0; i < this.a; i++) {
            qtrVar.n(this.b[i] >>> 3, this.c[i]);
        }
    }

    public final void l(qtr qtrVar) throws IOException {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    qtrVar.s(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    qtrVar.o(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    qtrVar.h(i4, (zzdf) obj);
                } else if (i3 == 3) {
                    qtrVar.k(i4);
                    ((eqr) obj).l(qtrVar);
                    qtrVar.zzh(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(new zzeq("Protocol message tag had invalid wire type."));
                    }
                    qtrVar.zzk(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void m(int i) {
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

    public eqr() {
        this(0, new int[8], new Object[8], true);
    }
}
