package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;
import java.util.List;

/* loaded from: classes3.dex */
public final class k1 extends u1<k1, a> implements oas {
    private static final k1 zzc;
    private static volatile gds<k1> zzd;
    private int zze;
    private String zzf = "";
    private e5s<zzft$zzd> zzg = u1.A();

    public static final class a extends u1.a<k1, a> implements oas {
        public a() {
            super(k1.zzc);
        }

        public /* synthetic */ a(i1 i1Var) {
            this();
        }
    }

    static {
        k1 k1Var = new k1();
        zzc = k1Var;
        u1.s(k1.class, k1Var);
    }

    public final String F() {
        return this.zzf;
    }

    public final List<zzft$zzd> G() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = i1.a[i - 1];
        i1 i1Var = null;
        switch (i2) {
            case 1:
                return new k1();
            case 2:
                return new a(i1Var);
            case 3:
                return u1.q(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", zzft$zzd.class});
            case 4:
                return zzc;
            case 5:
                gds<k1> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (k1.class) {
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
