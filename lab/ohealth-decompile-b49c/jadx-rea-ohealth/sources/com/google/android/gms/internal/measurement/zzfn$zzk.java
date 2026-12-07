package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.google.android.gms.internal.measurement.z0;
import com.oplus.aiunit.vision.d5s;
import com.oplus.aiunit.vision.e5s;
import com.oplus.aiunit.vision.gds;
import com.oplus.aiunit.vision.o4s;
import com.oplus.aiunit.vision.oas;
import kotlin.text.Typography;

/* loaded from: classes3.dex */
public final class zzfn$zzk extends u1<zzfn$zzk, a> implements oas {
    private static final zzfn$zzk zzc;
    private static volatile gds<zzfn$zzk> zzd;
    private int zze;
    private int zzf = 1;
    private e5s<z0> zzg = u1.A();

    public static final class a extends u1.a<zzfn$zzk, a> implements oas {
        public a() {
            super(zzfn$zzk.zzc);
        }

        public final a q(z0.a aVar) {
            n();
            ((zzfn$zzk) this.j).F((z0) ((u1) aVar.zzag()));
            return this;
        }

        public /* synthetic */ a(t0 t0Var) {
            this();
        }
    }

    public enum zzb implements o4s {
        RADS(1),
        PROVISIONING(2);

        private final int zzd;

        zzb(int i) {
            this.zzd = i;
        }

        public static d5s zzb() {
            return h1.a;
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
            if (i == 1) {
                return RADS;
            }
            if (i != 2) {
                return null;
            }
            return PROVISIONING;
        }
    }

    static {
        zzfn$zzk zzfn_zzk = new zzfn$zzk();
        zzc = zzfn_zzk;
        u1.s(zzfn$zzk.class, zzfn_zzk);
    }

    public static a E() {
        return zzc.v();
    }

    public final void F(z0 z0Var) {
        z0Var.getClass();
        e5s<z0> e5sVar = this.zzg;
        if (!e5sVar.zzc()) {
            this.zzg = u1.n(e5sVar);
        }
        this.zzg.add(z0Var);
    }

    @Override // com.google.android.gms.internal.measurement.u1
    public final Object p(int i, Object obj, Object obj2) {
        gds cVar;
        int i2 = t0.a[i - 1];
        t0 t0Var = null;
        switch (i2) {
            case 1:
                return new zzfn$zzk();
            case 2:
                return new a(t0Var);
            case 3:
                return u1.q(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zze", "zzf", zzb.zzb(), "zzg", z0.class});
            case 4:
                return zzc;
            case 5:
                gds<zzfn$zzk> gdsVar = zzd;
                if (gdsVar != null) {
                    return gdsVar;
                }
                synchronized (zzfn$zzk.class) {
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
