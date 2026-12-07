package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.a1;
import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class y0 extends u1<y0, a> implements oas {
    private static final y0 zzc;
    private static volatile gds<y0> zzd;
    private int zze;
    private e5s<a1> zzf = u1.A();
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    public static final class a extends u1.a<y0, a> implements oas {
        public a() {
            super(y0.zzc);
        }

        public final a A(long j) {
            n();
            ((y0) this.j).T(j);
            return this;
        }

        public final a1 C(int i) {
            return ((y0) this.j).E(i);
        }

        public final long D() {
            return ((y0) this.j).W();
        }

        public final a E() {
            n();
            ((y0) this.j).f0();
            return this;
        }

        public final String F() {
            return ((y0) this.j).a0();
        }

        public final List<a1> G() {
            return Collections.unmodifiableList(((y0) this.j).b0());
        }

        public final boolean H() {
            return ((y0) this.j).e0();
        }

        public final int q() {
            return ((y0) this.j).R();
        }

        public final a r(int i) {
            n();
            ((y0) this.j).S(i);
            return this;
        }

        public final a s(int i, a1.a aVar) {
            n();
            ((y0) this.j).F(i, (a1) ((u1) aVar.zzag()));
            return this;
        }

        public final a t(int i, a1 a1Var) {
            n();
            ((y0) this.j).F(i, a1Var);
            return this;
        }

        public final a u(long j) {
            n();
            ((y0) this.j).G(j);
            return this;
        }

        public final a v(a1.a aVar) {
            n();
            ((y0) this.j).O((a1) ((u1) aVar.zzag()));
            return this;
        }

        public final a w(a1 a1Var) {
            n();
            ((y0) this.j).O(a1Var);
            return this;
        }

        public final a x(Iterable<? extends a1> iterable) {
            n();
            ((y0) this.j).P(iterable);
            return this;
        }

        public final a y(String str) {
            n();
            ((y0) this.j).Q(str);
            return this;
        }

        public final long z() {
            return ((y0) this.j).V();
        }

        public /* synthetic */ a(t0 t0Var) {
            this();
        }
    }

    static {
        y0 y0Var = new y0();
        zzc = y0Var;
        u1.s(y0.class, y0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(long j) {
        this.zze |= 4;
        this.zzi = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(a1 a1Var) {
        a1Var.getClass();
        g0();
        this.zzf.add(a1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(String str) {
        str.getClass();
        this.zze |= 1;
        this.zzg = str;
    }

    public static a X() {
        return zzc.v();
    }

    public final a1 E(int i) {
        return this.zzf.get(i);
    }

    public final void F(int i, a1 a1Var) {
        a1Var.getClass();
        g0();
        this.zzf.set(i, a1Var);
    }

    public final void P(Iterable<? extends a1> iterable) {
        g0();
        n1.h(iterable, this.zzf);
    }

    public final int R() {
        return this.zzf.size();
    }

    public final void S(int i) {
        g0();
        this.zzf.remove(i);
    }

    public final void T(long j) {
        this.zze |= 2;
        this.zzh = j;
    }

    public final long V() {
        return this.zzi;
    }

    public final long W() {
        return this.zzh;
    }

    public final String a0() {
        return this.zzg;
    }

    public final List<a1> b0() {
        return this.zzf;
    }

    public final boolean c0() {
        return (this.zze & 8) != 0;
    }

    public final boolean d0() {
        return (this.zze & 4) != 0;
    }

    public final boolean e0() {
        return (this.zze & 2) != 0;
    }

    public final void f0() {
        this.zzf = u1.A();
    }

    public final void g0() {
        e5s<a1> e5sVar = this.zzf;
        if (e5sVar.zzc()) {
            return;
        }
        this.zzf = u1.n(e5sVar);
    }

    public final int l() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = t0.a[i - 1];
        t0 t0Var = null;
        switch (i2) {
            case 1:
                return new y0();
            case 2:
                return new a(t0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", a1.class, "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                gds<y0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (y0.class) {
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
