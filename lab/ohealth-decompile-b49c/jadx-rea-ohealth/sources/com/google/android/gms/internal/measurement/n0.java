package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;

/* loaded from: classes3.dex */
public final class n0 extends u1<n0, a> implements oas {
    private static final n0 zzc;
    private static volatile gds<n0> zzd;
    private int zze;
    private int zzf = 14;
    private int zzg = 11;
    private int zzh = 60;

    public static final class a extends u1.a<n0, a> implements oas {
        public a() {
            super(n0.zzc);
        }

        public /* synthetic */ a(j0 j0Var) {
            this();
        }
    }

    static {
        n0 n0Var = new n0();
        zzc = n0Var;
        u1.s(n0.class, n0Var);
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = j0.a[i - 1];
        j0 j0Var = null;
        switch (i2) {
            case 1:
                return new n0();
            case 2:
                return new a(j0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                gds<n0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (n0.class) {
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
