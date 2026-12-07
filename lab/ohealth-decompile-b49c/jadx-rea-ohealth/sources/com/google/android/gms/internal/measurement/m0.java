package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.l0;
import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class m0 extends u1<m0, a> implements oas {
    private static final m0 zzc;
    private static volatile gds<m0> zzd;
    private int zze;
    private long zzf;
    private int zzh;
    private boolean zzm;
    private zzfj$zza zzr;
    private n0 zzs;
    private q0 zzt;
    private o0 zzu;
    private String zzg = "";
    private e5s<p0> zzi = u1.A();
    private e5s<l0> zzj = u1.A();
    private e5s<d0> zzk = u1.A();
    private String zzl = "";
    private e5s<l1> zzn = u1.A();
    private e5s<k0> zzo = u1.A();
    private String zzp = "";
    private String zzq = "";

    public static final class a extends u1.a<m0, a> implements oas {
        public a() {
            super(m0.zzc);
        }

        public final int q() {
            return ((m0) this.j).I();
        }

        public final l0 r(int i) {
            return ((m0) this.j).E(i);
        }

        public final a s(int i, l0.a aVar) {
            n();
            ((m0) this.j).F(i, (l0) ((u1) aVar.zzag()));
            return this;
        }

        public final a t() {
            n();
            ((m0) this.j).b0();
            return this;
        }

        public final String u() {
            return ((m0) this.j).Q();
        }

        public final List<d0> v() {
            return Collections.unmodifiableList(((m0) this.j).R());
        }

        public final List<k0> w() {
            return Collections.unmodifiableList(((m0) this.j).S());
        }

        public /* synthetic */ a(j0 j0Var) {
            this();
        }
    }

    static {
        m0 m0Var = new m0();
        zzc = m0Var;
        u1.s(m0.class, m0Var);
    }

    public static a L() {
        return zzc.v();
    }

    public static m0 N() {
        return zzc;
    }

    public final l0 E(int i) {
        return this.zzj.get(i);
    }

    public final void F(int i, l0 l0Var) {
        l0Var.getClass();
        e5s<l0> e5sVar = this.zzj;
        if (!e5sVar.zzc()) {
            this.zzj = u1.n(e5sVar);
        }
        this.zzj.set(i, l0Var);
    }

    public final int I() {
        return this.zzj.size();
    }

    public final long J() {
        return this.zzf;
    }

    public final zzfj$zza K() {
        zzfj$zza zzfj_zza = this.zzr;
        return zzfj_zza == null ? zzfj$zza.F() : zzfj_zza;
    }

    public final q0 O() {
        q0 q0Var = this.zzt;
        return q0Var == null ? q0.F() : q0Var;
    }

    public final String P() {
        return this.zzg;
    }

    public final String Q() {
        return this.zzp;
    }

    public final List<d0> R() {
        return this.zzk;
    }

    public final List<k0> S() {
        return this.zzo;
    }

    public final List<l1> T() {
        return this.zzn;
    }

    public final List<p0> U() {
        return this.zzi;
    }

    public final boolean V() {
        return this.zzm;
    }

    public final boolean W() {
        return (this.zze & 128) != 0;
    }

    public final boolean X() {
        return (this.zze & 2) != 0;
    }

    public final boolean Z() {
        return (this.zze & 512) != 0;
    }

    public final boolean a0() {
        return (this.zze & 1) != 0;
    }

    public final void b0() {
        this.zzk = u1.A();
    }

    public final int l() {
        return this.zzn.size();
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        j0 j0Var = null;
        switch (j0.a[i - 1]) {
            case 1:
                return new m0();
            case 2:
                return new a(j0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0010\u0000\u0001\u0001\u0012\u0010\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", p0.class, "zzj", l0.class, "zzk", d0.class, "zzl", "zzm", "zzn", l1.class, "zzo", k0.class, "zzp", "zzq", "zzr", "zzs", "zzt", "zzu"});
            case 4:
                return zzc;
            case 5:
                gds<m0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (m0.class) {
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
