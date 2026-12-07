package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;

/* loaded from: classes3.dex */
public final class l0 extends u1<l0, a> implements oas {
    private static final l0 zzc;
    private static volatile gds<l0> zzd;
    private int zze;
    private String zzf = "";
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    public static final class a extends u1.a<l0, a> implements oas {
        public a() {
            super(l0.zzc);
        }

        public final int q() {
            return ((l0) this.j).l();
        }

        public final a r(String str) {
            n();
            ((l0) this.j).F(str);
            return this;
        }

        public final String s() {
            return ((l0) this.j).H();
        }

        public final boolean t() {
            return ((l0) this.j).J();
        }

        public final boolean u() {
            return ((l0) this.j).K();
        }

        public final boolean v() {
            return ((l0) this.j).L();
        }

        public final boolean w() {
            return ((l0) this.j).M();
        }

        public final boolean zzc() {
            return ((l0) this.j).I();
        }

        public /* synthetic */ a(j0 j0Var) {
            this();
        }
    }

    static {
        l0 l0Var = new l0();
        zzc = l0Var;
        u1.s(l0.class, l0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(String str) {
        str.getClass();
        this.zze |= 1;
        this.zzf = str;
    }

    public final String H() {
        return this.zzf;
    }

    public final boolean I() {
        return this.zzg;
    }

    public final boolean J() {
        return this.zzh;
    }

    public final boolean K() {
        return (this.zze & 2) != 0;
    }

    public final boolean L() {
        return (this.zze & 4) != 0;
    }

    public final boolean M() {
        return (this.zze & 8) != 0;
    }

    public final int l() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = j0.a[i - 1];
        j0 j0Var = null;
        switch (i2) {
            case 1:
                return new l0();
            case 2:
                return new a(j0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                gds<l0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (l0.class) {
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
