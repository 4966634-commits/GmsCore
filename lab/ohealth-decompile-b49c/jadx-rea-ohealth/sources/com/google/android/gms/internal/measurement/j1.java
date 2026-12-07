package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;
import java.util.List;

/* loaded from: classes3.dex */
public final class j1 extends u1<j1, a> implements oas {
    private static final j1 zzc;
    private static volatile gds<j1> zzd;
    private e5s<k1> zze = u1.A();

    public static final class a extends u1.a<j1, a> implements oas {
        public a() {
            super(j1.zzc);
        }

        public /* synthetic */ a(i1 i1Var) {
            this();
        }
    }

    static {
        j1 j1Var = new j1();
        zzc = j1Var;
        u1.s(j1.class, j1Var);
    }

    public static j1 F() {
        return zzc;
    }

    public final List<k1> G() {
        return this.zze;
    }

    public final int l() {
        return this.zze.size();
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = i1.a[i - 1];
        i1 i1Var = null;
        switch (i2) {
            case 1:
                return new j1();
            case 2:
                return new a(i1Var);
            case 3:
                return u1.q(zzc, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", k1.class});
            case 4:
                return zzc;
            case 5:
                gds<j1> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (j1.class) {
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
