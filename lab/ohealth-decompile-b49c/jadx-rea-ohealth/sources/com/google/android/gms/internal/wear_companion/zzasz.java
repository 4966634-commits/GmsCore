package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzasz extends zzjjo implements zzjlh {
    private static final zzasz zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzjml zze;
    private int zzf;

    static {
        zzasz zzaszVar = new zzasz();
        zzg = zzaszVar;
        zzjjo.zzaw(zzasz.class, zzaszVar);
    }

    private zzasz() {
    }

    public static zzasz zzc() {
        return zzg;
    }

    public final zzjml zza() {
        zzjml zzjmlVar = this.zze;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzasx.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzasz();
            case 2:
                return new zzasy(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzasz.class) {
                    try {
                        zzjjjVar = zzh;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzg);
                            zzh = zzjjjVar;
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

    public final zzaqw zzb() {
        int i = this.zzf;
        zzaqw zzaqwVar = zzaqw.END_SESSION_UNSPECIFIED_STATUS;
        zzaqw zzaqwVar2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 5 ? i != 6 ? i != 7 ? null : zzaqw.END_STATUS_ABORTED_SESSION_PERSISTENCE_ERROR : zzaqw.END_STATUS_ABROTED_WATCHFACE_CRASHES : zzaqw.END_STATUS_ABORTED_MANUALLY : zzaqw.END_STATUS_ABORTED_PREEMPTED : zzaqw.END_STATUS_ABORTED_UNKNOWN_ERROR : zzaqw.END_STATUS_COMMITTED : zzaqw.END_SESSION_UNSPECIFIED_STATUS;
        return zzaqwVar2 == null ? zzaqw.UNRECOGNIZED : zzaqwVar2;
    }
}
