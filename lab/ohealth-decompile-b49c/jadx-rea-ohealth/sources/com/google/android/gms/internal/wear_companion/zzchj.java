package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzchj extends zzjjo implements zzjlh {
    private static final zzchj zze;
    private static volatile zzjlo zzf;
    private boolean zzb;

    static {
        zzchj zzchjVar = new zzchj();
        zze = zzchjVar;
        zzjjo.zzaw(zzchj.class, zzchjVar);
    }

    private zzchj() {
    }

    public static zzchi zzb() {
        return (zzchi) zze.zzar();
    }

    public static zzchj zzc() {
        return zze;
    }

    public final boolean zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzchh.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzchj();
            case 2:
                return new zzchi(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzchj.class) {
                    try {
                        zzjjjVar = zzf;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zze);
                            zzf = zzjjjVar;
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

    public final /* synthetic */ void zzd(boolean z) {
        this.zzb = z;
    }
}
