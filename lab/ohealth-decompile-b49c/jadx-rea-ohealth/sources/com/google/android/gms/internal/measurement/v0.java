package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;

/* loaded from: classes3.dex */
public final class v0 extends u1<v0, a> implements oas {
    private static final v0 zzc;
    private static volatile gds<v0> zzd;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    public static final class a extends u1.a<v0, a> implements oas {
        public a() {
            super(v0.zzc);
        }

        public final a q(boolean z) {
            n();
            ((v0) this.j).G(z);
            return this;
        }

        public final a r(boolean z) {
            n();
            ((v0) this.j).J(z);
            return this;
        }

        public final a s(boolean z) {
            n();
            ((v0) this.j).M(z);
            return this;
        }

        public final a t(boolean z) {
            n();
            ((v0) this.j).O(z);
            return this;
        }

        public final a u(boolean z) {
            n();
            ((v0) this.j).R(z);
            return this;
        }

        public final a v(boolean z) {
            n();
            ((v0) this.j).U(z);
            return this;
        }

        public final a w(boolean z) {
            n();
            ((v0) this.j).X(z);
            return this;
        }

        public /* synthetic */ a(t0 t0Var) {
            this();
        }
    }

    static {
        v0 v0Var = new v0();
        zzc = v0Var;
        u1.s(v0.class, v0Var);
    }

    public static a E() {
        return zzc.v();
    }

    public static v0 K() {
        return zzc;
    }

    public final void G(boolean z) {
        this.zze |= 32;
        this.zzk = z;
    }

    public final void J(boolean z) {
        this.zze |= 16;
        this.zzj = z;
    }

    public final void M(boolean z) {
        this.zze |= 1;
        this.zzf = z;
    }

    public final void O(boolean z) {
        this.zze |= 64;
        this.zzl = z;
    }

    public final boolean P() {
        return this.zzk;
    }

    public final void R(boolean z) {
        this.zze |= 2;
        this.zzg = z;
    }

    public final boolean S() {
        return this.zzj;
    }

    public final void U(boolean z) {
        this.zze |= 4;
        this.zzh = z;
    }

    public final boolean V() {
        return this.zzf;
    }

    public final void X(boolean z) {
        this.zze |= 8;
        this.zzi = z;
    }

    public final boolean Z() {
        return this.zzl;
    }

    public final boolean a0() {
        return this.zzg;
    }

    public final boolean b0() {
        return this.zzh;
    }

    public final boolean c0() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = t0.a[i - 1];
        t0 t0Var = null;
        switch (i2) {
            case 1:
                return new v0();
            case 2:
                return new a(t0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzc;
            case 5:
                gds<v0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (v0.class) {
                    try {
                        cVar = zzd;
                        if (cVar == null) {
                            cVar = new u1.c(zzc);
                            zzd = cVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return cVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
