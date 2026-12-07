package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.o5s;
import com.oplus.aiunit.vision.oas;
import java.util.List;

/* loaded from: classes3.dex */
public final class d1 extends u1<d1, a> implements oas {
    private static final d1 zzc;
    private static volatile gds<d1> zzd;
    private o5s zze = u1.z();
    private o5s zzf = u1.z();
    private e5s<x0> zzg = u1.A();
    private e5s<e1> zzh = u1.A();

    public static final class a extends u1.a<d1, a> implements oas {
        public a() {
            super(d1.zzc);
        }

        public final a q() {
            n();
            ((d1) this.j).b0();
            return this;
        }

        public final a r(Iterable<? extends x0> iterable) {
            n();
            ((d1) this.j).G(iterable);
            return this;
        }

        public final a s() {
            n();
            ((d1) this.j).c0();
            return this;
        }

        public final a t(Iterable<? extends Long> iterable) {
            n();
            ((d1) this.j).K(iterable);
            return this;
        }

        public final a u() {
            n();
            ((d1) this.j).d0();
            return this;
        }

        public final a v(Iterable<? extends e1> iterable) {
            n();
            ((d1) this.j).O(iterable);
            return this;
        }

        public final a w() {
            n();
            ((d1) this.j).e0();
            return this;
        }

        public final a x(Iterable<? extends Long> iterable) {
            n();
            ((d1) this.j).S(iterable);
            return this;
        }

        public /* synthetic */ a(t0 t0Var) {
            this();
        }
    }

    static {
        d1 d1Var = new d1();
        zzc = d1Var;
        u1.s(d1.class, d1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(Iterable<? extends x0> iterable) {
        e5s<x0> e5sVar = this.zzg;
        if (!e5sVar.zzc()) {
            this.zzg = u1.n(e5sVar);
        }
        n1.h(iterable, this.zzg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(Iterable<? extends Long> iterable) {
        o5s o5sVar = this.zzf;
        if (!o5sVar.zzc()) {
            this.zzf = u1.o(o5sVar);
        }
        n1.h(iterable, this.zzf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(Iterable<? extends e1> iterable) {
        e5s<e1> e5sVar = this.zzh;
        if (!e5sVar.zzc()) {
            this.zzh = u1.n(e5sVar);
        }
        n1.h(iterable, this.zzh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(Iterable<? extends Long> iterable) {
        o5s o5sVar = this.zze;
        if (!o5sVar.zzc()) {
            this.zze = u1.o(o5sVar);
        }
        n1.h(iterable, this.zze);
    }

    public static a T() {
        return zzc.v();
    }

    public static d1 V() {
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0() {
        this.zzg = u1.A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0() {
        this.zzf = u1.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0() {
        this.zze = u1.z();
    }

    public final int H() {
        return this.zzf.size();
    }

    public final int L() {
        return this.zzh.size();
    }

    public final int P() {
        return this.zze.size();
    }

    public final List<x0> W() {
        return this.zzg;
    }

    public final List<Long> X() {
        return this.zzf;
    }

    public final List<e1> Z() {
        return this.zzh;
    }

    public final List<Long> a0() {
        return this.zze;
    }

    public final void d0() {
        this.zzh = u1.A();
    }

    public final int l() {
        return this.zzg.size();
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = t0.a[i - 1];
        t0 t0Var = null;
        switch (i2) {
            case 1:
                return new d1();
            case 2:
                return new a(t0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", x0.class, "zzh", e1.class});
            case 4:
                return zzc;
            case 5:
                gds<d1> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (d1.class) {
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
