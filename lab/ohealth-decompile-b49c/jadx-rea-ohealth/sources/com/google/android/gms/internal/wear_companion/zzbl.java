package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbl extends zzjjo implements zzjlh {
    private static final zzbl zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private int zze = 1;
    private zzjkg zzf = zzjjo.zzaF();

    static {
        zzbl zzblVar = new zzbl();
        zzg = zzblVar;
        zzjjo.zzaw(zzbl.class, zzblVar);
    }

    private zzbl() {
    }

    public static zzbh zza() {
        return (zzbh) zzg.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbg.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbl();
            case 2:
                return new zzbh(bArr);
            case 3:
                int i2 = zzbk.zza;
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zze", zzbj.zza, "zzf", zzaz.class});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbl.class) {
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

    public final /* synthetic */ void zzc(int i) {
        this.zze = zzbk.zza(i);
        this.zzb |= 1;
    }
}
