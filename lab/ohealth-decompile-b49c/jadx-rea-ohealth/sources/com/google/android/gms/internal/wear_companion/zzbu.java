package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbu extends zzjjo implements zzjlh {
    private static final zzbu zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private int zze = 1;
    private zzjkg zzf = zzjjo.zzaF();

    static {
        zzbu zzbuVar = new zzbu();
        zzg = zzbuVar;
        zzjjo.zzaw(zzbu.class, zzbuVar);
    }

    private zzbu() {
    }

    public static zzbu zza() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbp.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbu();
            case 2:
                return new zzbq(bArr);
            case 3:
                int i2 = zzbt.zza;
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0003\u001b", new Object[]{"zzb", "zze", zzbs.zza, "zzf", zzaz.class});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbu.class) {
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

    public final int zzc() {
        int iZza = zzbt.zza(this.zze);
        return iZza == 0 ? zzbt.zza : iZza;
    }
}
