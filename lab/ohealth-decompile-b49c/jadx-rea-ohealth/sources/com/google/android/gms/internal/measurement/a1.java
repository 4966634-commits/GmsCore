package com.google.android.gms.internal.measurement;

import androidx.camera.video.AudioStats;
import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;
import java.util.List;

/* loaded from: classes3.dex */
public final class a1 extends u1<a1, a> implements oas {
    private static final a1 zzc;
    private static volatile gds<a1> zzd;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = "";
    private String zzg = "";
    private e5s<a1> zzk = u1.A();

    public static final class a extends u1.a<a1, a> implements oas {
        public a() {
            super(a1.zzc);
        }

        public final a A() {
            n();
            ((a1) this.j).m0();
            return this;
        }

        public final String C() {
            return ((a1) this.j).b0();
        }

        public final String D() {
            return ((a1) this.j).c0();
        }

        public final int q() {
            return ((a1) this.j).T();
        }

        public final a r(double d) {
            n();
            ((a1) this.j).F(d);
            return this;
        }

        public final a s(long j) {
            n();
            ((a1) this.j).G(j);
            return this;
        }

        public final a t(a aVar) {
            n();
            ((a1) this.j).Z((a1) ((u1) aVar.zzag()));
            return this;
        }

        public final a u(Iterable<? extends a1> iterable) {
            n();
            ((a1) this.j).N(iterable);
            return this;
        }

        public final a v(String str) {
            n();
            ((a1) this.j).O(str);
            return this;
        }

        public final a w() {
            n();
            ((a1) this.j).j0();
            return this;
        }

        public final a x(String str) {
            n();
            ((a1) this.j).S(str);
            return this;
        }

        public final a y() {
            n();
            ((a1) this.j).k0();
            return this;
        }

        public final a z() {
            n();
            ((a1) this.j).l0();
            return this;
        }

        public /* synthetic */ a(t0 t0Var) {
            this();
        }
    }

    static {
        a1 a1Var = new a1();
        zzc = a1Var;
        u1.s(a1.class, a1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(long j) {
        this.zze |= 4;
        this.zzh = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(Iterable<? extends a1> iterable) {
        n0();
        n1.h(iterable, this.zzk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(String str) {
        str.getClass();
        this.zze |= 1;
        this.zzf = str;
    }

    public static a X() {
        return zzc.v();
    }

    public final double E() {
        return this.zzj;
    }

    public final void F(double d) {
        this.zze |= 16;
        this.zzj = d;
    }

    public final float P() {
        return this.zzi;
    }

    public final void S(String str) {
        str.getClass();
        this.zze |= 2;
        this.zzg = str;
    }

    public final int T() {
        return this.zzk.size();
    }

    public final long V() {
        return this.zzh;
    }

    public final void Z(a1 a1Var) {
        a1Var.getClass();
        n0();
        this.zzk.add(a1Var);
    }

    public final String b0() {
        return this.zzf;
    }

    public final String c0() {
        return this.zzg;
    }

    public final List<a1> d0() {
        return this.zzk;
    }

    public final boolean e0() {
        return (this.zze & 16) != 0;
    }

    public final boolean f0() {
        return (this.zze & 8) != 0;
    }

    public final boolean g0() {
        return (this.zze & 4) != 0;
    }

    public final boolean h0() {
        return (this.zze & 1) != 0;
    }

    public final boolean i0() {
        return (this.zze & 2) != 0;
    }

    public final void j0() {
        this.zze &= -17;
        this.zzj = AudioStats.AUDIO_AMPLITUDE_NONE;
    }

    public final void k0() {
        this.zze &= -5;
        this.zzh = 0L;
    }

    public final void l0() {
        this.zzk = u1.A();
    }

    public final void m0() {
        this.zze &= -3;
        this.zzg = zzc.zzg;
    }

    public final void n0() {
        e5s<a1> e5sVar = this.zzk;
        if (e5sVar.zzc()) {
            return;
        }
        this.zzk = u1.n(e5sVar);
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = t0.a[i - 1];
        t0 t0Var = null;
        switch (i2) {
            case 1:
                return new a1();
            case 2:
                return new a(t0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", a1.class});
            case 4:
                return zzc;
            case 5:
                gds<a1> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (a1.class) {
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
