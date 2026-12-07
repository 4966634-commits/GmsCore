package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;

/* loaded from: classes3.dex */
public final class o0 extends u1<o0, a> implements oas {
    private static final o0 zzc;
    private static volatile gds<o0> zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    public static final class a extends u1.a<o0, a> implements oas {
        public a() {
            super(o0.zzc);
        }

        public /* synthetic */ a(j0 j0Var) {
            this();
        }
    }

    static {
        o0 o0Var = new o0();
        zzc = o0Var;
        u1.s(o0.class, o0Var);
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = j0.a[i - 1];
        j0 j0Var = null;
        switch (i2) {
            case 1:
                return new o0();
            case 2:
                return new a(j0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                gds<o0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (o0.class) {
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
