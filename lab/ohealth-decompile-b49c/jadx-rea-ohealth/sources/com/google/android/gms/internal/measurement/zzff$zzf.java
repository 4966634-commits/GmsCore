package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.d5s;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.o4s;
import com.oplus.aiunit.vision.oas;
import java.util.List;
import kotlin.text.Typography;

/* loaded from: classes3.dex */
public final class zzff$zzf extends u1<zzff$zzf, a> implements oas {
    private static final zzff$zzf zzc;
    private static volatile gds<zzff$zzf> zzd;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = "";
    private e5s<String> zzi = u1.A();

    public static final class a extends u1.a<zzff$zzf, a> implements oas {
        public a() {
            super(zzff$zzf.zzc);
        }

        public /* synthetic */ a(c0 c0Var) {
            this();
        }
    }

    public enum zzb implements o4s {
        UNKNOWN_MATCH_TYPE(0),
        REGEXP(1),
        BEGINS_WITH(2),
        ENDS_WITH(3),
        PARTIAL(4),
        EXACT(5),
        IN_LIST(6);

        private final int zzi;

        zzb(int i) {
            this.zzi = i;
        }

        public static d5s zzb() {
            return i0.a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzi + " name=" + name() + Typography.greater;
        }

        @Override // com.oplus.aiunit.vision.o4s
        public final int zza() {
            return this.zzi;
        }

        public static zzb zza(int i) {
            switch (i) {
                case 0:
                    return UNKNOWN_MATCH_TYPE;
                case 1:
                    return REGEXP;
                case 2:
                    return BEGINS_WITH;
                case 3:
                    return ENDS_WITH;
                case 4:
                    return PARTIAL;
                case 5:
                    return EXACT;
                case 6:
                    return IN_LIST;
                default:
                    return null;
            }
        }
    }

    static {
        zzff$zzf zzff_zzf = new zzff$zzf();
        zzc = zzff_zzf;
        u1.s(zzff$zzf.class, zzff_zzf);
    }

    public static zzff$zzf G() {
        return zzc;
    }

    public final zzb E() {
        zzb zzbVarZza = zzb.zza(this.zzf);
        return zzbVarZza == null ? zzb.UNKNOWN_MATCH_TYPE : zzbVarZza;
    }

    public final String H() {
        return this.zzg;
    }

    public final List<String> I() {
        return this.zzi;
    }

    public final boolean J() {
        return this.zzh;
    }

    public final boolean K() {
        return (this.zze & 4) != 0;
    }

    public final boolean L() {
        return (this.zze & 2) != 0;
    }

    public final boolean M() {
        return (this.zze & 1) != 0;
    }

    public final int l() {
        return this.zzi.size();
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = c0.a[i - 1];
        c0 c0Var = null;
        switch (i2) {
            case 1:
                return new zzff$zzf();
            case 2:
                return new a(c0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", zzb.zzb(), "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                gds<zzff$zzf> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (zzff$zzf.class) {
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
