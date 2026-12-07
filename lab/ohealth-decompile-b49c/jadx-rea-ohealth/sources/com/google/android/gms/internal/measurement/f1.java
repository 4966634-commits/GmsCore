package com.google.android.gms.internal.measurement;

import androidx.camera.video.AudioStats;
import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;

/* loaded from: classes3.dex */
public final class f1 extends u1<f1, a> implements oas {
    private static final f1 zzc;
    private static volatile gds<f1> zzd;
    private int zze;
    private long zzf;
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private float zzj;
    private double zzk;

    public static final class a extends u1.a<f1, a> implements oas {
        public a() {
            super(f1.zzc);
        }

        public final a q() {
            n();
            ((f1) this.j).f0();
            return this;
        }

        public final a r(double d) {
            n();
            ((f1) this.j).F(d);
            return this;
        }

        public final a s(long j) {
            n();
            ((f1) this.j).G(j);
            return this;
        }

        public final a t(String str) {
            n();
            ((f1) this.j).L(str);
            return this;
        }

        public final a u() {
            n();
            ((f1) this.j).g0();
            return this;
        }

        public final a v(long j) {
            n();
            ((f1) this.j).N(j);
            return this;
        }

        public final a w(String str) {
            n();
            ((f1) this.j).R(str);
            return this;
        }

        public final a x() {
            n();
            ((f1) this.j).h0();
            return this;
        }

        public /* synthetic */ a(t0 t0Var) {
            this();
        }
    }

    static {
        f1 f1Var = new f1();
        zzc = f1Var;
        u1.s(f1.class, f1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(double d) {
        this.zze |= 32;
        this.zzk = d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(long j) {
        this.zze |= 8;
        this.zzi = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(String str) {
        str.getClass();
        this.zze |= 2;
        this.zzg = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(long j) {
        this.zze |= 1;
        this.zzf = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(String str) {
        str.getClass();
        this.zze |= 4;
        this.zzh = str;
    }

    public static a V() {
        return zzc.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0() {
        this.zze &= -33;
        this.zzk = AudioStats.AUDIO_AMPLITUDE_NONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g0() {
        this.zze &= -9;
        this.zzi = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0() {
        this.zze &= -5;
        this.zzh = zzc.zzh;
    }

    public final double E() {
        return this.zzk;
    }

    public final float M() {
        return this.zzj;
    }

    public final long S() {
        return this.zzi;
    }

    public final long U() {
        return this.zzf;
    }

    public final String X() {
        return this.zzg;
    }

    public final String Z() {
        return this.zzh;
    }

    public final boolean a0() {
        return (this.zze & 32) != 0;
    }

    public final boolean b0() {
        return (this.zze & 16) != 0;
    }

    public final boolean c0() {
        return (this.zze & 8) != 0;
    }

    public final boolean d0() {
        return (this.zze & 1) != 0;
    }

    public final boolean e0() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = t0.a[i - 1];
        t0 t0Var = null;
        switch (i2) {
            case 1:
                return new f1();
            case 2:
                return new a(t0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                gds<f1> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (f1.class) {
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
