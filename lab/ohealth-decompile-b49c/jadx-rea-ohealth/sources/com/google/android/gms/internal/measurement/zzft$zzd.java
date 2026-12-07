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
public final class zzft$zzd extends u1<zzft$zzd, a> implements oas {
    private static final zzft$zzd zzc;
    private static volatile gds<zzft$zzd> zzd;
    private int zze;
    private int zzf;
    private e5s<zzft$zzd> zzg = u1.A();
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private double zzk;

    public static final class a extends u1.a<zzft$zzd, a> implements oas {
        public a() {
            super(zzft$zzd.zzc);
        }

        public /* synthetic */ a(i1 i1Var) {
            this();
        }
    }

    public enum zzb implements o4s {
        UNKNOWN(0),
        STRING(1),
        NUMBER(2),
        BOOLEAN(3),
        STATEMENT(4);

        private final int zzg;

        zzb(int i) {
            this.zzg = i;
        }

        public static d5s zzb() {
            return m1.a;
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
                return UNKNOWN;
            }
            if (i == 1) {
                return STRING;
            }
            if (i == 2) {
                return NUMBER;
            }
            if (i == 3) {
                return BOOLEAN;
            }
            if (i != 4) {
                return null;
            }
            return STATEMENT;
        }
    }

    static {
        zzft$zzd zzft_zzd = new zzft$zzd();
        zzc = zzft_zzd;
        u1.s(zzft$zzd.class, zzft_zzd);
    }

    public final double E() {
        return this.zzk;
    }

    public final zzb F() {
        zzb zzbVarZza = zzb.zza(this.zzf);
        return zzbVarZza == null ? zzb.UNKNOWN : zzbVarZza;
    }

    public final String H() {
        return this.zzh;
    }

    public final String I() {
        return this.zzi;
    }

    public final List<zzft$zzd> J() {
        return this.zzg;
    }

    public final boolean K() {
        return this.zzj;
    }

    public final boolean L() {
        return (this.zze & 8) != 0;
    }

    public final boolean M() {
        return (this.zze & 16) != 0;
    }

    public final boolean N() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = i1.a[i - 1];
        i1 i1Var = null;
        switch (i2) {
            case 1:
                return new zzft$zzd();
            case 2:
                return new a(i1Var);
            case 3:
                return u1.q(zzc, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", zzb.zzb(), "zzg", zzft$zzd.class, "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                gds<zzft$zzd> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (zzft$zzd.class) {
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
