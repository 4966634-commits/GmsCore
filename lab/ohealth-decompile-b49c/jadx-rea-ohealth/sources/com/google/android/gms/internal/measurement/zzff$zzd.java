package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.d5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.o4s;
import com.oplus.aiunit.vision.oas;
import kotlin.text.Typography;

/* loaded from: classes3.dex */
public final class zzff$zzd extends u1<zzff$zzd, a> implements oas {
    private static final zzff$zzd zzc;
    private static volatile gds<zzff$zzd> zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    public static final class a extends u1.a<zzff$zzd, a> implements oas {
        public a() {
            super(zzff$zzd.zzc);
        }

        public /* synthetic */ a(c0 c0Var) {
            this();
        }
    }

    public enum zzb implements o4s {
        UNKNOWN_COMPARISON_TYPE(0),
        LESS_THAN(1),
        GREATER_THAN(2),
        EQUAL(3),
        BETWEEN(4);

        private final int zzg;

        zzb(int i) {
            this.zzg = i;
        }

        public static d5s zzb() {
            return h0.a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + Typography.greater;
        }

        @Override // com.oplus.aiunit.vision.o4s
        public final int zza() {
            return this.zzg;
        }

        public static zzb zza(int i) {
            if (i == 0) {
                return UNKNOWN_COMPARISON_TYPE;
            }
            if (i == 1) {
                return LESS_THAN;
            }
            if (i == 2) {
                return GREATER_THAN;
            }
            if (i == 3) {
                return EQUAL;
            }
            if (i != 4) {
                return null;
            }
            return BETWEEN;
        }
    }

    static {
        zzff$zzd zzff_zzd = new zzff$zzd();
        zzc = zzff_zzd;
        u1.s(zzff$zzd.class, zzff_zzd);
    }

    public static zzff$zzd G() {
        return zzc;
    }

    public final zzb E() {
        zzb zzbVarZza = zzb.zza(this.zzf);
        return zzbVarZza == null ? zzb.UNKNOWN_COMPARISON_TYPE : zzbVarZza;
    }

    public final String H() {
        return this.zzh;
    }

    public final String I() {
        return this.zzj;
    }

    public final String J() {
        return this.zzi;
    }

    public final boolean K() {
        return this.zzg;
    }

    public final boolean L() {
        return (this.zze & 1) != 0;
    }

    public final boolean M() {
        return (this.zze & 4) != 0;
    }

    public final boolean N() {
        return (this.zze & 2) != 0;
    }

    public final boolean O() {
        return (this.zze & 16) != 0;
    }

    public final boolean P() {
        return (this.zze & 8) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = c0.a[i - 1];
        c0 c0Var = null;
        switch (i2) {
            case 1:
                return new zzff$zzd();
            case 2:
                return new a(c0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", zzb.zzb(), "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                gds<zzff$zzd> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (zzff$zzd.class) {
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
