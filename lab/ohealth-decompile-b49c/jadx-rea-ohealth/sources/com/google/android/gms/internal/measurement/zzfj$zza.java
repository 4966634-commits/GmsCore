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
public final class zzfj$zza extends u1<zzfj$zza, a> implements oas {
    private static final zzfj$zza zzc;
    private static volatile gds<zzfj$zza> zzd;
    private int zze;
    private boolean zzi;
    private e5s<b> zzf = u1.A();
    private e5s<c> zzg = u1.A();
    private e5s<d> zzh = u1.A();
    private e5s<b> zzj = u1.A();

    public static final class a extends u1.a<zzfj$zza, a> implements oas {
        public a() {
            super(zzfj$zza.zzc);
        }

        public /* synthetic */ a(j0 j0Var) {
            this();
        }
    }

    public static final class b extends u1<b, a> implements oas {
        private static final b zzc;
        private static volatile gds<b> zzd;
        private int zze;
        private int zzf;
        private int zzg;

        public static final class a extends u1.a<b, a> implements oas {
            public a() {
                super(b.zzc);
            }

            public /* synthetic */ a(j0 j0Var) {
                this();
            }
        }

        static {
            b bVar = new b();
            zzc = bVar;
            u1.s(b.class, bVar);
        }

        public final zzd F() {
            zzd zzdVarZza = zzd.zza(this.zzg);
            return zzdVarZza == null ? zzd.CONSENT_STATUS_UNSPECIFIED : zzdVarZza;
        }

        public final zze G() {
            zze zzeVarZza = zze.zza(this.zzf);
            return zzeVarZza == null ? zze.CONSENT_TYPE_UNSPECIFIED : zzeVarZza;
        }

        @Override // com.google.android.gms.internal.measurement.u1
        public final Object p(int i, Object obj, Object obj2) {
            gds cVar;
            int i2 = j0.a[i - 1];
            j0 j0Var = null;
            switch (i2) {
                case 1:
                    return new b();
                case 2:
                    return new a(j0Var);
                case 3:
                    return u1.q(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", zze.zzb(), "zzg", zzd.zzb()});
                case 4:
                    return zzc;
                case 5:
                    gds<b> gdsVar = zzd;
                    if (gdsVar != null) {
                        return gdsVar;
                    }
                    synchronized (b.class) {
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

    public static final class c extends u1<c, a> implements oas {
        private static final c zzc;
        private static volatile gds<c> zzd;
        private int zze;
        private int zzf;
        private int zzg;

        public static final class a extends u1.a<c, a> implements oas {
            public a() {
                super(c.zzc);
            }

            public /* synthetic */ a(j0 j0Var) {
                this();
            }
        }

        static {
            c cVar = new c();
            zzc = cVar;
            u1.s(c.class, cVar);
        }

        public final zze F() {
            zze zzeVarZza = zze.zza(this.zzg);
            return zzeVarZza == null ? zze.CONSENT_TYPE_UNSPECIFIED : zzeVarZza;
        }

        public final zze G() {
            zze zzeVarZza = zze.zza(this.zzf);
            return zzeVarZza == null ? zze.CONSENT_TYPE_UNSPECIFIED : zzeVarZza;
        }

        @Override // com.google.android.gms.internal.measurement.u1
        public final Object p(int i, Object obj, Object obj2) {
            gds cVar;
            int i2 = j0.a[i - 1];
            j0 j0Var = null;
            switch (i2) {
                case 1:
                    return new c();
                case 2:
                    return new a(j0Var);
                case 3:
                    return u1.q(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", zze.zzb(), "zzg", zze.zzb()});
                case 4:
                    return zzc;
                case 5:
                    gds<c> gdsVar = zzd;
                    if (gdsVar != null) {
                        return gdsVar;
                    }
                    synchronized (c.class) {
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

    public static final class d extends u1<d, a> implements oas {
        private static final d zzc;
        private static volatile gds<d> zzd;
        private int zze;
        private String zzf = "";
        private String zzg = "";

        public static final class a extends u1.a<d, a> implements oas {
            public a() {
                super(d.zzc);
            }

            public /* synthetic */ a(j0 j0Var) {
                this();
            }
        }

        static {
            d dVar = new d();
            zzc = dVar;
            u1.s(d.class, dVar);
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
                    return new d();
                case 2:
                    return new a(j0Var);
                case 3:
                    return u1.q(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
                case 4:
                    return zzc;
                case 5:
                    gds<d> gdsVar = zzd;
                    if (gdsVar != null) {
                        return gdsVar;
                    }
                    synchronized (d.class) {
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

    public enum zzd implements o4s {
        CONSENT_STATUS_UNSPECIFIED(0),
        GRANTED(1),
        DENIED(2);

        private final int zze;

        zzd(int i) {
            this.zze = i;
        }

        public static d5s zzb() {
            return r0.a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zzd.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + Typography.greater;
        }

        @Override // com.oplus.aiunit.vision.o4s
        public final int zza() {
            return this.zze;
        }

        public static zzd zza(int i) {
            if (i == 0) {
                return CONSENT_STATUS_UNSPECIFIED;
            }
            if (i == 1) {
                return GRANTED;
            }
            if (i != 2) {
                return null;
            }
            return DENIED;
        }
    }

    public enum zze implements o4s {
        CONSENT_TYPE_UNSPECIFIED(0),
        AD_STORAGE(1),
        ANALYTICS_STORAGE(2),
        AD_USER_DATA(3),
        AD_PERSONALIZATION(4);

        private final int zzg;

        zze(int i) {
            this.zzg = i;
        }

        public static d5s zzb() {
            return s0.a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + zze.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + Typography.greater;
        }

        @Override // com.oplus.aiunit.vision.o4s
        public final int zza() {
            return this.zzg;
        }

        public static zze zza(int i) {
            if (i == 0) {
                return CONSENT_TYPE_UNSPECIFIED;
            }
            if (i == 1) {
                return AD_STORAGE;
            }
            if (i == 2) {
                return ANALYTICS_STORAGE;
            }
            if (i == 3) {
                return AD_USER_DATA;
            }
            if (i != 4) {
                return null;
            }
            return AD_PERSONALIZATION;
        }
    }

    static {
        zzfj$zza zzfj_zza = new zzfj$zza();
        zzc = zzfj_zza;
        u1.s(zzfj$zza.class, zzfj_zza);
    }

    public static zzfj$zza F() {
        return zzc;
    }

    public final List<d> G() {
        return this.zzh;
    }

    public final List<b> H() {
        return this.zzf;
    }

    public final List<c> I() {
        return this.zzg;
    }

    public final List<b> J() {
        return this.zzj;
    }

    public final boolean K() {
        return this.zzi;
    }

    public final boolean L() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = j0.a[i - 1];
        j0 j0Var = null;
        switch (i2) {
            case 1:
                return new zzfj$zza();
            case 2:
                return new a(j0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zze", "zzf", b.class, "zzg", c.class, "zzh", d.class, "zzi", "zzj", b.class});
            case 4:
                return zzc;
            case 5:
                gds<zzfj$zza> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (zzfj$zza.class) {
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
