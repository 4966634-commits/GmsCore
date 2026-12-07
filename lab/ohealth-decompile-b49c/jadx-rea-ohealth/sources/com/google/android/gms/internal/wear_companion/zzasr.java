package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzasr extends zzjjo implements zzjlh {
    private static final zzasr zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzjjr zze;
    private int zzf;
    private zzjhx zzg = zzjhx.zzb;

    static {
        zzasr zzasrVar = new zzasr();
        zzh = zzasrVar;
        zzjjo.zzaw(zzasr.class, zzasrVar);
    }

    private zzasr() {
    }

    public static zzasr zzd() {
        return zzh;
    }

    public final zzjjr zza() {
        zzjjr zzjjrVar = this.zze;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzasp.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzasr();
            case 2:
                return new zzasq(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\n", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzasr.class) {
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

    public final zzast zzb() {
        int i = this.zzf;
        zzast zzastVar = zzast.SCREENSHOT_RESPONSE_STATUS_UNSPECIFIED;
        zzast zzastVar2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? null : zzast.SCREENSHOT_RESPONSE_STATUS_ERROR_INVALID_ARGUMENTS : zzast.SCREENSHOT_RESPONSE_STATUS_COMPLICATION_PREVIEW_NOT_AVAILABLE : zzast.SCREENSHOT_RESPONSE_STATUS_ERROR_SESSION_NOT_ACTIVE : zzast.SCREENSHOT_RESPONSE_STATUS_ERROR_UNKNOWN : zzast.SCREENSHOT_RESPONSE_STATUS_SUCCESS : zzast.SCREENSHOT_RESPONSE_STATUS_UNSPECIFIED;
        return zzastVar2 == null ? zzast.UNRECOGNIZED : zzastVar2;
    }

    public final zzjhx zzc() {
        return this.zzg;
    }
}
