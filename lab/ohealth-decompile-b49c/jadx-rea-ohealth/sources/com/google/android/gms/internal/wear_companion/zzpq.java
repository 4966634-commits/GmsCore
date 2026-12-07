package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzpq extends zzjjo implements zzjlh {
    private static final zzpq zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private boolean zze;
    private boolean zzf;

    static {
        zzpq zzpqVar = new zzpq();
        zzg = zzpqVar;
        zzjjo.zzaw(zzpq.class, zzpqVar);
    }

    private zzpq() {
    }

    public static zzpp zzc() {
        return (zzpp) zzg.zzar();
    }

    public static zzpq zzd() {
        return zzg;
    }

    public final boolean zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzpo.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzpq();
            case 2:
                return new zzpp(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzpq.class) {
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

    public final boolean zzb() {
        return this.zzf;
    }

    public final /* synthetic */ void zze(boolean z) {
        this.zzb |= 1;
        this.zze = z;
    }

    public final /* synthetic */ void zzg(boolean z) {
        this.zzb |= 2;
        this.zzf = z;
    }
}
