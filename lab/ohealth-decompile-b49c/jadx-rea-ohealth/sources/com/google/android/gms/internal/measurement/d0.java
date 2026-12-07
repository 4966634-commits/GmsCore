package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.e0;
import com.google.android.gms.internal.measurement.g0;
import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;
import java.util.List;

/* loaded from: classes3.dex */
public final class d0 extends u1<d0, a> implements oas {
    private static final d0 zzc;
    private static volatile gds<d0> zzd;
    private int zze;
    private int zzf;
    private e5s<g0> zzg = u1.A();
    private e5s<e0> zzh = u1.A();
    private boolean zzi;
    private boolean zzj;

    public static final class a extends u1.a<d0, a> implements oas {
        public a() {
            super(d0.zzc);
        }

        public final int q() {
            return ((d0) this.j).J();
        }

        public final a r(int i, e0.a aVar) {
            n();
            ((d0) this.j).F(i, (e0) ((u1) aVar.zzag()));
            return this;
        }

        public final a s(int i, g0.a aVar) {
            n();
            ((d0) this.j).G(i, (g0) ((u1) aVar.zzag()));
            return this;
        }

        public final e0 t(int i) {
            return ((d0) this.j).E(i);
        }

        public final int u() {
            return ((d0) this.j).L();
        }

        public final g0 v(int i) {
            return ((d0) this.j).K(i);
        }

        public /* synthetic */ a(c0 c0Var) {
            this();
        }
    }

    static {
        d0 d0Var = new d0();
        zzc = d0Var;
        u1.s(d0.class, d0Var);
    }

    public final e0 E(int i) {
        return this.zzh.get(i);
    }

    public final void F(int i, e0 e0Var) {
        e0Var.getClass();
        e5s<e0> e5sVar = this.zzh;
        if (!e5sVar.zzc()) {
            this.zzh = u1.n(e5sVar);
        }
        this.zzh.set(i, e0Var);
    }

    public final void G(int i, g0 g0Var) {
        g0Var.getClass();
        e5s<g0> e5sVar = this.zzg;
        if (!e5sVar.zzc()) {
            this.zzg = u1.n(e5sVar);
        }
        this.zzg.set(i, g0Var);
    }

    public final int J() {
        return this.zzh.size();
    }

    public final g0 K(int i) {
        return this.zzg.get(i);
    }

    public final int L() {
        return this.zzg.size();
    }

    public final List<e0> N() {
        return this.zzh;
    }

    public final List<g0> O() {
        return this.zzg;
    }

    public final boolean P() {
        return (this.zze & 1) != 0;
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
                return new d0();
            case 2:
                return new a(c0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", g0.class, "zzh", e0.class, "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                gds<d0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (d0.class) {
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
