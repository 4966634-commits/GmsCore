package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;

/* loaded from: classes3.dex */
public final class g0 extends u1<g0, a> implements oas {
    private static final g0 zzc;
    private static volatile gds<g0> zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private f0 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    public static final class a extends u1.a<g0, a> implements oas {
        public a() {
            super(g0.zzc);
        }

        public final a q(String str) {
            n();
            ((g0) this.j).F(str);
            return this;
        }

        public /* synthetic */ a(c0 c0Var) {
            this();
        }
    }

    static {
        g0 g0Var = new g0();
        zzc = g0Var;
        u1.s(g0.class, g0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(String str) {
        str.getClass();
        this.zze |= 2;
        this.zzg = str;
    }

    public static a H() {
        return zzc.v();
    }

    public final f0 G() {
        f0 f0Var = this.zzh;
        return f0Var == null ? f0.H() : f0Var;
    }

    public final String J() {
        return this.zzg;
    }

    public final boolean K() {
        return this.zzi;
    }

    public final boolean L() {
        return this.zzj;
    }

    public final boolean M() {
        return this.zzk;
    }

    public final boolean N() {
        return (this.zze & 1) != 0;
    }

    public final boolean O() {
        return (this.zze & 32) != 0;
    }

    public final int l() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = c0.a[i - 1];
        c0 c0Var = null;
        switch (i2) {
            case 1:
                return new g0();
            case 2:
                return new a(c0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                gds<g0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (g0.class) {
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
