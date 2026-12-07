package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.oas;
import java.util.List;

/* loaded from: classes3.dex */
public final class l1 extends u1<l1, a> implements oas {
    private static final l1 zzc;
    private static volatile gds<l1> zzd;
    private int zze;
    private e5s<zzft$zzd> zzf = u1.A();
    private j1 zzg;

    public static final class a extends u1.a<l1, a> implements oas {
        public a() {
            super(l1.zzc);
        }

        public /* synthetic */ a(i1 i1Var) {
            this();
        }
    }

    static {
        l1 l1Var = new l1();
        zzc = l1Var;
        u1.s(l1.class, l1Var);
    }

    public final j1 E() {
        j1 j1Var = this.zzg;
        return j1Var == null ? j1.F() : j1Var;
    }

    public final List<zzft$zzd> G() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = i1.a[i - 1];
        i1 i1Var = null;
        switch (i2) {
            case 1:
                return new l1();
            case 2:
                return new a(i1Var);
            case 3:
                return u1.q(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", zzft$zzd.class, "zzg"});
            case 4:
                return zzc;
            case 5:
                gds<l1> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (l1.class) {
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
