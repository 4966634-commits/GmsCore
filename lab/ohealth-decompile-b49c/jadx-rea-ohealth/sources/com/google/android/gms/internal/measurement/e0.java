package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;
import java.util.List;

/* loaded from: classes3.dex */
public final class e0 extends u1<e0, a> implements oas {
    private static final e0 zzc;
    private static volatile gds<e0> zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private e5s<f0> zzh = u1.A();
    private boolean zzi;
    private zzff$zzd zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    public static final class a extends u1.a<e0, a> implements oas {
        public a() {
            super(e0.zzc);
        }

        public final int q() {
            return ((e0) this.j).l();
        }

        public final a r(int i, f0 f0Var) {
            n();
            ((e0) this.j).F(i, f0Var);
            return this;
        }

        public final a s(String str) {
            n();
            ((e0) this.j).I(str);
            return this;
        }

        public final f0 t(int i) {
            return ((e0) this.j).E(i);
        }

        public final String u() {
            return ((e0) this.j).N();
        }

        public /* synthetic */ a(c0 c0Var) {
            this();
        }
    }

    static {
        e0 e0Var = new e0();
        zzc = e0Var;
        u1.s(e0.class, e0Var);
    }

    public static a K() {
        return zzc.v();
    }

    public final f0 E(int i) {
        return this.zzh.get(i);
    }

    public final void F(int i, f0 f0Var) {
        f0Var.getClass();
        e5s<f0> e5sVar = this.zzh;
        if (!e5sVar.zzc()) {
            this.zzh = u1.n(e5sVar);
        }
        this.zzh.set(i, f0Var);
    }

    public final void I(String str) {
        str.getClass();
        this.zze |= 2;
        this.zzg = str;
    }

    public final int J() {
        return this.zzf;
    }

    public final zzff$zzd M() {
        zzff$zzd zzff_zzd = this.zzj;
        return zzff_zzd == null ? zzff$zzd.G() : zzff_zzd;
    }

    public final String N() {
        return this.zzg;
    }

    public final List<f0> O() {
        return this.zzh;
    }

    public final boolean P() {
        return this.zzk;
    }

    public final boolean Q() {
        return this.zzl;
    }

    public final boolean R() {
        return this.zzm;
    }

    public final boolean S() {
        return (this.zze & 8) != 0;
    }

    public final boolean T() {
        return (this.zze & 1) != 0;
    }

    public final boolean U() {
        return (this.zze & 64) != 0;
    }

    public final int l() {
        return this.zzh.size();
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = c0.a[i - 1];
        c0 c0Var = null;
        switch (i2) {
            case 1:
                return new e0();
            case 2:
                return new a(c0Var);
            case 3:
                return u1.q(zzc, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", f0.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzc;
            case 5:
                gds<e0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (e0.class) {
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
