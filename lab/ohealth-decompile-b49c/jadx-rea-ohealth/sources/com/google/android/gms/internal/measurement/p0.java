package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;

/* loaded from: classes3.dex */
public final class p0 extends u1<p0, a> implements oas {
    private static final p0 zzc;
    private static volatile gds<p0> zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    public static final class a extends u1.a<p0, a> implements oas {
        public a() {
            super(p0.zzc);
        }

        public /* synthetic */ a(j0 j0Var) {
            this();
        }
    }

    static {
        p0 p0Var = new p0();
        zzc = p0Var;
        u1.s(p0.class, p0Var);
    }

    public final String F() {
        return this.zzf;
    }

    public final String G() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = j0.a[i - 1];
        j0 j0Var = null;
        switch (i2) {
            case 1:
                return new p0();
            case 2:
                return new a(j0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                gds<p0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (p0.class) {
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
