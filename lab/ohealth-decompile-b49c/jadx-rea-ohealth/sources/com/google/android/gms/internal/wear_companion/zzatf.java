package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzatf extends zzjjo implements zzjlh {
    private static final zzatf zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzjml zze;
    private int zzf;
    private zzjml zzg;

    static {
        zzatf zzatfVar = new zzatf();
        zzh = zzatfVar;
        zzjjo.zzaw(zzatf.class, zzatfVar);
    }

    private zzatf() {
    }

    public static zzatf zze() {
        return zzh;
    }

    public final zzjml zza() {
        zzjml zzjmlVar = this.zze;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzatd.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzatf();
            case 2:
                return new zzate(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzatf.class) {
                    try {
                        zzjjjVar = zzi;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzh);
                            zzi = zzjjjVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return zzjjjVar;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    public final zzarb zzb() {
        zzarb zzarbVar;
        int i = this.zzf;
        zzarb zzarbVar2 = zzarb.START_SESSION_UNSPECIFIED_STATUS;
        switch (i) {
            case 0:
                zzarbVar = zzarb.START_SESSION_UNSPECIFIED_STATUS;
                break;
            case 1:
                zzarbVar = zzarb.START_SESSION_SUCCESS;
                break;
            case 2:
                zzarbVar = zzarb.START_SESSION_FAILED_UNKNOWN_REASON;
                break;
            case 3:
                zzarbVar = zzarb.START_SESSION_FAILED_OTHER_SESSION_IN_PROGRESS;
                break;
            case 4:
                zzarbVar = zzarb.START_SESSION_FAILED_INVALID_ARGUMENTS_PASSED;
                break;
            case 5:
                zzarbVar = zzarb.START_SESSION_FAILED_COULD_NOT_BIND_TO_WATCH_FACE;
                break;
            case 6:
                zzarbVar = zzarb.START_SESSION_FAILED_HEADLESS_WATCH_FACE_NOT_AVAILABLE;
                break;
            default:
                zzarbVar = null;
                break;
        }
        return zzarbVar == null ? zzarb.UNRECOGNIZED : zzarbVar;
    }

    public final boolean zzc() {
        return (this.zzb & 2) != 0;
    }

    public final zzjml zzd() {
        zzjml zzjmlVar = this.zzg;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }
}
