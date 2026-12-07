package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.c1;
import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.d5s;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.o4s;
import com.oplus.aiunit.vision.oas;
import java.util.List;
import kotlin.text.Typography;

/* loaded from: classes3.dex */
public final class zzfn$zzi extends u1<zzfn$zzi, a> implements oas {
    private static final zzfn$zzi zzc;
    private static volatile gds<zzfn$zzi> zzd;
    private int zze;
    private e5s<c1> zzf = u1.A();
    private String zzg = "";
    private String zzh = "";
    private int zzi;

    public static final class a extends u1.a<zzfn$zzi, a> implements oas {
        public a() {
            super(zzfn$zzi.zzc);
        }

        public final int q() {
            return ((zzfn$zzi) this.j).l();
        }

        public final a r(c1.a aVar) {
            n();
            ((zzfn$zzi) this.j).H((c1) ((u1) aVar.zzag()));
            return this;
        }

        public final a s(String str) {
            n();
            ((zzfn$zzi) this.j).I(str);
            return this;
        }

        public final c1 t(int i) {
            return ((zzfn$zzi) this.j).E(0);
        }

        public /* synthetic */ a(t0 t0Var) {
            this();
        }
    }

    public enum zzb implements o4s {
        SDK(0),
        SGTM(1);

        private final int zzd;

        zzb(int i) {
            this.zzd = i;
        }

        public static d5s zzb() {
            return g1.a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + Typography.greater;
        }

        @Override // com.oplus.aiunit.vision.o4s
        public final int zza() {
            return this.zzd;
        }

        public static zzb zza(int i) {
            if (i == 0) {
                return SDK;
            }
            if (i != 1) {
                return null;
            }
            return SGTM;
        }
    }

    static {
        zzfn$zzi zzfn_zzi = new zzfn$zzi();
        zzc = zzfn_zzi;
        u1.s(zzfn$zzi.class, zzfn_zzi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(c1 c1Var) {
        c1Var.getClass();
        e5s<c1> e5sVar = this.zzf;
        if (!e5sVar.zzc()) {
            this.zzf = u1.n(e5sVar);
        }
        this.zzf.add(c1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(String str) {
        str.getClass();
        this.zze |= 2;
        this.zzh = str;
    }

    public static a J() {
        return zzc.v();
    }

    public final c1 E(int i) {
        return this.zzf.get(0);
    }

    public final String L() {
        return this.zzh;
    }

    public final List<c1> M() {
        return this.zzf;
    }

    public final boolean N() {
        return (this.zze & 2) != 0;
    }

    public final int l() {
        return this.zzf.size();
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = t0.a[i - 1];
        t0 t0Var = null;
        switch (i2) {
            case 1:
                return new zzfn$zzi();
            case 2:
                return new a(t0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zze", "zzf", c1.class, "zzg", "zzh", "zzi", zzb.zzb()});
            case 4:
                return zzc;
            case 5:
                gds<zzfn$zzi> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (zzfn$zzi.class) {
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
