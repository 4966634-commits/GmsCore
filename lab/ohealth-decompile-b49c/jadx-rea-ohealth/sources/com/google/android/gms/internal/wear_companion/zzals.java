package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzals extends zzjjo implements zzjlh {
    private static final zzals zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzals zzalsVar = new zzals();
        zzf = zzalsVar;
        zzjjo.zzaw(zzals.class, zzalsVar);
    }

    private zzals() {
    }

    public static zzalo zza() {
        return (zzalo) zzf.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaln.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzals();
            case 2:
                return new zzalo(bArr);
            case 3:
                int i2 = zzalr.zza;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzalq.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzals.class) {
                    try {
                        zzjjjVar = zzg;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzf);
                            zzg = zzjjjVar;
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
        this.zze = zzalr.zza(i);
        this.zzb |= 1;
    }
}
