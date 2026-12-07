package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;

/* loaded from: classes3.dex */
public final class k0 extends u1<k0, a> implements oas {
    private static final k0 zzc;
    private static volatile gds<k0> zzd;
    private int zze;
    private String zzf = "";
    private e5s<o0> zzg = u1.A();
    private boolean zzh;

    public static final class a extends u1.a<k0, a> implements oas {
        public a() {
            super(k0.zzc);
        }

        public /* synthetic */ a(j0 j0Var) {
            this();
        }
    }

    static {
        k0 k0Var = new k0();
        zzc = k0Var;
        u1.s(k0.class, k0Var);
    }

    public final String F() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = j0.a[i - 1];
        j0 j0Var = null;
        switch (i2) {
            case 1:
                return new k0();
            case 2:
                return new a(j0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", o0.class, "zzh"});
            case 4:
                return zzc;
            case 5:
                gds<k0> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (k0.class) {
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
