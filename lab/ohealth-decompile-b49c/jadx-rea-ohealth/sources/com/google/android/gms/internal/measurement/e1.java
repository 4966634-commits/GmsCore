package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.o5s;
import com.oplus.aiunit.vision.oas;
import java.util.List;

/* loaded from: classes3.dex */
public final class e1 extends u1<e1, a> implements oas {
    private static final e1 zzc;
    private static volatile gds<e1> zzd;
    private int zze;
    private int zzf;
    private o5s zzg = u1.z();

    public static final class a extends u1.a<e1, a> implements oas {
        public a() {
            super(e1.zzc);
        }

        public final a q(int i) {
            n();
            ((e1) this.j).J(i);
            return this;
        }

        public final a r(Iterable<? extends Long> iterable) {
            n();
            ((e1) this.j).H(iterable);
            return this;
        }

        public /* synthetic */ a(t0 t0Var) {
            this();
        }
    }

    static {
        e1 e1Var = new e1();
        zzc = e1Var;
        u1.s(e1.class, e1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(Iterable<? extends Long> iterable) {
        o5s o5sVar = this.zzg;
        if (!o5sVar.zzc()) {
            this.zzg = u1.o(o5sVar);
        }
        n1.h(iterable, this.zzg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(int i) {
        this.zze |= 1;
        this.zzf = i;
    }

    public static a K() {
        return zzc.v();
    }

    public final long E(int i) {
        return this.zzg.zzb(i);
    }

    public final int I() {
        return this.zzf;
    }

    public final List<Long> M() {
        return this.zzg;
    }

    public final boolean N() {
        return (this.zze & 1) != 0;
    }

    public final int l() {
        return this.zzg.size();
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = t0.a[i - 1];
        t0 t0Var = null;
        switch (i2) {
            case 1:
                return new e1();
            case 2:
                return new a(t0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                gds<e1> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (e1.class) {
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
