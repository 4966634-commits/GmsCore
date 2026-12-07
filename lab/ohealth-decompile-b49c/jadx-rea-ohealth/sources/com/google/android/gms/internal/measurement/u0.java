package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;

/* loaded from: classes3.dex */
public final class u0 extends u1<u0, a> implements oas {
    private static final u0 zzc;
    private static volatile gds<u0> zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";

    public static final class a extends u1.a<u0, a> implements oas {
        public a() {
            super(u0.zzc);
        }

        public /* synthetic */ a(t0 t0Var) {
            this();
        }
    }

    static {
        u0 u0Var = new u0();
        zzc = u0Var;
        u1.s(u0.class, u0Var);
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = t0.a[i - 1];
        t0 t0Var = null;
        switch (i2) {
            case 1:
                return new u0();
            case 2:
                return new a(t0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzc;
            case 5:
                gds<u0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (u0.class) {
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
