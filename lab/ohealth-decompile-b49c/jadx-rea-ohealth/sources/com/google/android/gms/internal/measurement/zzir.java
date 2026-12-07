package com.google.android.gms.internal.measurement;

import androidx.work.WorkInfo;
import com.oplus.aiunit.vision.gis;
import com.oplus.aiunit.vision.jas;
import com.oplus.aiunit.vision.n6s;
import com.oplus.aiunit.vision.p4s;
import com.oplus.aiunit.vision.pwr;
import com.oplus.aiunit.vision.v0s;
import com.oplus.aiunit.vision.yds;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
public abstract class zzir extends pwr {
    public static final Logger b = Logger.getLogger(zzir.class.getName());
    public static final boolean c = gis.w();
    public v0s a;

    public static class a extends zzir {
        public final byte[] d;
        public final int e;
        public int f;

        public a(byte[] bArr, int i, int i2) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if (((bArr.length - i2) | i2) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i2)));
            }
            this.d = bArr;
            this.f = 0;
            this.e = i2;
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void A0(int i, int i2) throws IOException {
            B0((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void B0(int i) throws IOException {
            while ((i & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
                try {
                    byte[] bArr = this.d;
                    int i2 = this.f;
                    this.f = i2 + 1;
                    bArr[i2] = (byte) (i | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                }
            }
            byte[] bArr2 = this.d;
            int i3 = this.f;
            this.f = i3 + 1;
            bArr2[i3] = (byte) i;
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void C0(int i, int i2) throws IOException {
            A0(i, 0);
            B0(i2);
        }

        public final void E0(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.d, this.f, i2);
                this.f += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void N(int i, jas jasVar) throws IOException {
            A0(1, 3);
            C0(2, i);
            A0(3, 2);
            Z(jasVar);
            A0(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void O(int i, String str) throws IOException {
            A0(i, 2);
            R(str);
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void P(int i, boolean z) throws IOException {
            A0(i, 0);
            x(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void Q(zzhx zzhxVar) throws IOException {
            B0(zzhxVar.zzb());
            zzhxVar.zza(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void R(String str) throws IOException {
            int i = this.f;
            try {
                int iO0 = zzir.o0(str.length() * 3);
                int iO02 = zzir.o0(str.length());
                if (iO02 != iO0) {
                    B0(z1.a(str));
                    this.f = z1.b(str, this.d, this.f, b());
                    return;
                }
                int i2 = i + iO02;
                this.f = i2;
                int iB = z1.b(str, this.d, i2, b());
                this.f = i;
                B0((iB - i) - iO02);
                this.f = iB;
            } catch (zzml e) {
                this.f = i;
                y(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new zza(e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void X(int i, zzhx zzhxVar) throws IOException {
            A0(i, 2);
            Q(zzhxVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void Y(int i, jas jasVar, yds ydsVar) throws IOException {
            A0(i, 2);
            B0(((n1) jasVar).g(ydsVar));
            ydsVar.a(jasVar, this.a);
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void Z(jas jasVar) throws IOException {
            B0(jasVar.a());
            jasVar.e(this);
        }

        @Override // com.oplus.aiunit.vision.pwr
        public final void a(byte[] bArr, int i, int i2) throws IOException {
            E0(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final int b() {
            return this.e - this.f;
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void f0(int i, zzhx zzhxVar) throws IOException {
            A0(1, 3);
            C0(2, i);
            X(3, zzhxVar);
            A0(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void m0(int i, long j) throws IOException {
            A0(i, 1);
            n0(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void n0(long j) throws IOException {
            try {
                byte[] bArr = this.d;
                int i = this.f;
                int i2 = i + 1;
                this.f = i2;
                bArr[i] = (byte) j;
                int i3 = i + 2;
                this.f = i3;
                bArr[i2] = (byte) (j >> 8);
                int i4 = i + 3;
                this.f = i4;
                bArr[i3] = (byte) (j >> 16);
                int i5 = i + 4;
                this.f = i5;
                bArr[i4] = (byte) (j >> 24);
                int i6 = i + 5;
                this.f = i6;
                bArr[i5] = (byte) (j >> 32);
                int i7 = i + 6;
                this.f = i7;
                bArr[i6] = (byte) (j >> 40);
                int i8 = i + 7;
                this.f = i8;
                bArr[i7] = (byte) (j >> 48);
                this.f = i + 8;
                bArr[i8] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void p0(int i, int i2) throws IOException {
            A0(i, 5);
            s0(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void s0(int i) throws IOException {
            try {
                byte[] bArr = this.d;
                int i2 = this.f;
                int i3 = i2 + 1;
                this.f = i3;
                bArr[i2] = (byte) i;
                int i4 = i2 + 2;
                this.f = i4;
                bArr[i3] = (byte) (i >> 8);
                int i5 = i2 + 3;
                this.f = i5;
                bArr[i4] = (byte) (i >> 16);
                this.f = i2 + 4;
                bArr[i5] = (byte) (i >>> 24);
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void t0(int i, int i2) throws IOException {
            A0(i, 0);
            x0(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void u0(int i, long j) throws IOException {
            A0(i, 0);
            v0(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void v0(long j) throws IOException {
            if (zzir.c && b() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.d;
                    int i = this.f;
                    this.f = i + 1;
                    gis.m(bArr, i, (byte) (((int) j) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.d;
                int i2 = this.f;
                this.f = i2 + 1;
                gis.m(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.d;
                    int i3 = this.f;
                    this.f = i3 + 1;
                    bArr3[i3] = (byte) (((int) j) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                }
            }
            byte[] bArr4 = this.d;
            int i4 = this.f;
            this.f = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void x(byte b) throws IOException {
            try {
                byte[] bArr = this.d;
                int i = this.f;
                this.f = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzir
        public final void x0(int i) throws IOException {
            if (i >= 0) {
                B0(i);
            } else {
                v0(i);
            }
        }
    }

    public static class zza extends IOException {
        public zza() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public zza(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        public zza(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }
    }

    public static int A(int i, int i2) {
        return o0(i << 3) + 4;
    }

    public static int B(int i, long j) {
        return o0(i << 3) + j0(j);
    }

    public static int C(int i, zzhx zzhxVar) {
        return (o0(8) << 1) + l0(2, i) + j(3, zzhxVar);
    }

    public static int D(int i, n6s n6sVar) {
        int iO0 = o0(i << 3);
        int iA = n6sVar.a();
        return iO0 + o0(iA) + iA;
    }

    public static int D0(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static int E(int i, jas jasVar, yds ydsVar) {
        return o0(i << 3) + t(jasVar, ydsVar);
    }

    public static int F(long j) {
        return j0(j);
    }

    public static int G(jas jasVar) {
        int iA = jasVar.a();
        return o0(iA) + iA;
    }

    public static zzir H(byte[] bArr) {
        return new a(bArr, 0, bArr.length);
    }

    public static int T(int i) {
        return j0(i);
    }

    public static int U(int i, int i2) {
        return o0(i << 3) + j0(i2);
    }

    public static int V(int i, long j) {
        return o0(i << 3) + 8;
    }

    public static int W(long j) {
        return 8;
    }

    public static int b0(int i) {
        return 4;
    }

    public static int c(double d) {
        return 8;
    }

    public static int c0(int i, int i2) {
        return o0(i << 3) + 4;
    }

    public static int d(float f) {
        return 4;
    }

    public static int d0(int i, long j) {
        return o0(i << 3) + j0(w0(j));
    }

    public static int e(int i) {
        return j0(i);
    }

    public static int e0(long j) {
        return j0(w0(j));
    }

    public static int f(int i, double d) {
        return o0(i << 3) + 8;
    }

    public static int g(int i, float f) {
        return o0(i << 3) + 4;
    }

    public static int g0(int i) {
        return o0(D0(i));
    }

    public static int h(int i, int i2) {
        return o0(i << 3) + j0(i2);
    }

    public static int h0(int i, int i2) {
        return o0(i << 3) + o0(D0(i2));
    }

    public static int i(int i, long j) {
        return o0(i << 3) + 8;
    }

    public static int i0(int i, long j) {
        return o0(i << 3) + j0(j);
    }

    public static int j(int i, zzhx zzhxVar) {
        int iO0 = o0(i << 3);
        int iZzb = zzhxVar.zzb();
        return iO0 + o0(iZzb) + iZzb;
    }

    public static int j0(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int k(int i, n6s n6sVar) {
        return (o0(8) << 1) + l0(2, i) + D(3, n6sVar);
    }

    public static int k0(int i) {
        return o0(i << 3);
    }

    public static int l(int i, jas jasVar) {
        return (o0(8) << 1) + l0(2, i) + o0(24) + G(jasVar);
    }

    public static int l0(int i, int i2) {
        return o0(i << 3) + o0(i2);
    }

    @Deprecated
    public static int m(int i, jas jasVar, yds ydsVar) {
        return (o0(i << 3) << 1) + ((n1) jasVar).g(ydsVar);
    }

    public static int n(int i, String str) {
        return o0(i << 3) + u(str);
    }

    public static int o(int i, boolean z) {
        return o0(i << 3) + 1;
    }

    public static int o0(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int p(long j) {
        return 8;
    }

    public static int q(zzhx zzhxVar) {
        int iZzb = zzhxVar.zzb();
        return o0(iZzb) + iZzb;
    }

    public static int r(n6s n6sVar) {
        int iA = n6sVar.a();
        return o0(iA) + iA;
    }

    @Deprecated
    public static int s(jas jasVar) {
        return jasVar.a();
    }

    public static int t(jas jasVar, yds ydsVar) {
        int iG = ((n1) jasVar).g(ydsVar);
        return o0(iG) + iG;
    }

    public static int u(String str) {
        int length;
        try {
            length = z1.a(str);
        } catch (zzml unused) {
            length = str.getBytes(p4s.a).length;
        }
        return o0(length) + length;
    }

    public static int v(boolean z) {
        return 1;
    }

    public static int w(byte[] bArr) {
        int length = bArr.length;
        return o0(length) + length;
    }

    public static long w0(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int z(int i) {
        return 4;
    }

    public abstract void A0(int i, int i2) throws IOException;

    public abstract void B0(int i) throws IOException;

    public abstract void C0(int i, int i2) throws IOException;

    public final void I() {
        if (b() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void J(double d) throws IOException {
        n0(Double.doubleToRawLongBits(d));
    }

    public final void K(float f) throws IOException {
        s0(Float.floatToRawIntBits(f));
    }

    public final void L(int i, double d) throws IOException {
        m0(i, Double.doubleToRawLongBits(d));
    }

    public final void M(int i, float f) throws IOException {
        p0(i, Float.floatToRawIntBits(f));
    }

    public abstract void N(int i, jas jasVar) throws IOException;

    public abstract void O(int i, String str) throws IOException;

    public abstract void P(int i, boolean z) throws IOException;

    public abstract void Q(zzhx zzhxVar) throws IOException;

    public abstract void R(String str) throws IOException;

    public final void S(boolean z) throws IOException {
        x(z ? (byte) 1 : (byte) 0);
    }

    public abstract void X(int i, zzhx zzhxVar) throws IOException;

    public abstract void Y(int i, jas jasVar, yds ydsVar) throws IOException;

    public abstract void Z(jas jasVar) throws IOException;

    public abstract int b();

    public abstract void f0(int i, zzhx zzhxVar) throws IOException;

    public abstract void m0(int i, long j) throws IOException;

    public abstract void n0(long j) throws IOException;

    public abstract void p0(int i, int i2) throws IOException;

    public final void q0(int i, long j) throws IOException {
        u0(i, w0(j));
    }

    public final void r0(long j) throws IOException {
        v0(w0(j));
    }

    public abstract void s0(int i) throws IOException;

    public abstract void t0(int i, int i2) throws IOException;

    public abstract void u0(int i, long j) throws IOException;

    public abstract void v0(long j) throws IOException;

    public abstract void x(byte b2) throws IOException;

    public abstract void x0(int i) throws IOException;

    public final void y(String str, zzml zzmlVar) throws IOException {
        b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzmlVar);
        byte[] bytes = str.getBytes(p4s.a);
        try {
            B0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new zza(e);
        }
    }

    public final void y0(int i, int i2) throws IOException {
        C0(i, D0(i2));
    }

    public final void z0(int i) throws IOException {
        B0(D0(i));
    }

    public zzir() {
    }
}
