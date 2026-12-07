package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.d1;
import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;

/* loaded from: classes3.dex */
public final class w0 extends u1<w0, a> implements oas {
    private static final w0 zzc;
    private static volatile gds<w0> zzd;
    private int zze;
    private int zzf;
    private d1 zzg;
    private d1 zzh;
    private boolean zzi;

    public static final class a extends u1.a<w0, a> implements oas {
        public a() {
            super(w0.zzc);
        }

        public final a q(int i) {
            n();
            ((w0) this.j).E(i);
            return this;
        }

        public final a r(d1.a aVar) {
            n();
            ((w0) this.j).I((d1) ((u1) aVar.zzag()));
            return this;
        }

        public final a s(d1 d1Var) {
            n();
            ((w0) this.j).M(d1Var);
            return this;
        }

        public final a t(boolean z) {
            n();
            ((w0) this.j).J(z);
            return this;
        }

        public /* synthetic */ a(t0 t0Var) {
            this();
        }
    }

    static {
        w0 w0Var = new w0();
        zzc = w0Var;
        u1.s(w0.class, w0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(d1 d1Var) {
        d1Var.getClass();
        this.zzg = d1Var;
        this.zze |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(boolean z) {
        this.zze |= 8;
        this.zzi = z;
    }

    public static a K() {
        return zzc.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(d1 d1Var) {
        d1Var.getClass();
        this.zzh = d1Var;
        this.zze |= 4;
    }

    public final void E(int i) {
        this.zze |= 1;
        this.zzf = i;
    }

    public final d1 O() {
        d1 d1Var = this.zzg;
        return d1Var == null ? d1.V() : d1Var;
    }

    public final d1 P() {
        d1 d1Var = this.zzh;
        return d1Var == null ? d1.V() : d1Var;
    }

    public final boolean Q() {
        return this.zzi;
    }

    public final boolean R() {
        return (this.zze & 1) != 0;
    }

    public final boolean S() {
        return (this.zze & 8) != 0;
    }

    public final boolean T() {
        return (this.zze & 4) != 0;
    }

    public final int l() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = t0.a[i - 1];
        t0 t0Var = null;
        switch (i2) {
            case 1:
                return new w0();
            case 2:
                return new a(t0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                gds<w0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (w0.class) {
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
