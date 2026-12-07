package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;

/* loaded from: classes3.dex */
public final class x0 extends u1<x0, a> implements oas {
    private static final x0 zzc;
    private static volatile gds<x0> zzd;
    private int zze;
    private int zzf;
    private long zzg;

    public static final class a extends u1.a<x0, a> implements oas {
        public a() {
            super(x0.zzc);
        }

        public final a q(int i) {
            n();
            ((x0) this.j).E(i);
            return this;
        }

        public final a r(long j) {
            n();
            ((x0) this.j).F(j);
            return this;
        }

        public /* synthetic */ a(t0 t0Var) {
            this();
        }
    }

    static {
        x0 x0Var = new x0();
        zzc = x0Var;
        u1.s(x0.class, x0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(int i) {
        this.zze |= 1;
        this.zzf = i;
    }

    public static a J() {
        return zzc.v();
    }

    public final void F(long j) {
        this.zze |= 2;
        this.zzg = j;
    }

    public final long I() {
        return this.zzg;
    }

    public final boolean L() {
        return (this.zze & 2) != 0;
    }

    public final boolean M() {
        return (this.zze & 1) != 0;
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
                return new x0();
            case 2:
                return new a(t0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                gds<x0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (x0.class) {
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
