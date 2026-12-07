package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;

/* loaded from: classes3.dex */
public final class f0 extends u1<f0, a> implements oas {
    private static final f0 zzc;
    private static volatile gds<f0> zzd;
    private int zze;
    private zzff$zzf zzf;
    private zzff$zzd zzg;
    private boolean zzh;
    private String zzi = "";

    public static final class a extends u1.a<f0, a> implements oas {
        public a() {
            super(f0.zzc);
        }

        public final a q(String str) {
            n();
            ((f0) this.j).G(str);
            return this;
        }

        public /* synthetic */ a(c0 c0Var) {
            this();
        }
    }

    static {
        f0 f0Var = new f0();
        zzc = f0Var;
        u1.s(f0.class, f0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(String str) {
        str.getClass();
        this.zze |= 8;
        this.zzi = str;
    }

    public static f0 H() {
        return zzc;
    }

    public final zzff$zzd I() {
        zzff$zzd zzff_zzd = this.zzg;
        return zzff_zzd == null ? zzff$zzd.G() : zzff_zzd;
    }

    public final zzff$zzf J() {
        zzff$zzf zzff_zzf = this.zzf;
        return zzff_zzf == null ? zzff$zzf.G() : zzff_zzf;
    }

    public final String K() {
        return this.zzi;
    }

    public final boolean L() {
        return this.zzh;
    }

    public final boolean M() {
        return (this.zze & 4) != 0;
    }

    public final boolean N() {
        return (this.zze & 2) != 0;
    }

    public final boolean O() {
        return (this.zze & 8) != 0;
    }

    public final boolean P() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = c0.a[i - 1];
        c0 c0Var = null;
        switch (i2) {
            case 1:
                return new f0();
            case 2:
                return new a(c0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                gds<f0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (f0.class) {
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
