package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;

/* loaded from: classes3.dex */
public final class b1 extends u1<b1, a> implements oas {
    private static final b1 zzc;
    private static volatile gds<b1> zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private u0 zzh;

    public static final class a extends u1.a<b1, a> implements oas {
        public a() {
            super(b1.zzc);
        }

        public /* synthetic */ a(t0 t0Var) {
            this();
        }
    }

    static {
        b1 b1Var = new b1();
        zzc = b1Var;
        u1.s(b1.class, b1Var);
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = t0.a[i - 1];
        t0 t0Var = null;
        switch (i2) {
            case 1:
                return new b1();
            case 2:
                return new a(t0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                gds<b1> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (b1.class) {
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
