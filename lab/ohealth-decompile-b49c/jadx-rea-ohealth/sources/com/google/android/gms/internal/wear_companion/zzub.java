package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzub extends zzjjo implements zzjlh {
    private static final zzub zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        zzub zzubVar = new zzub();
        zzi = zzubVar;
        zzjjo.zzaw(zzub.class, zzubVar);
    }

    private zzub() {
    }

    public static zzua zza() {
        return (zzua) zzi.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zztz.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzub();
            case 2:
                return new zzua(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzub.class) {
                    try {
                        zzjjjVar = zzj;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzi);
                            zzj = zzjjjVar;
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

    public final /* synthetic */ void zzb(int i) {
        this.zzb |= 1;
        this.zze = i;
    }

    public final /* synthetic */ void zzc(int i) {
        this.zzb |= 2;
        this.zzf = i;
    }

    public final /* synthetic */ void zzd(int i) {
        this.zzb |= 4;
        this.zzg = i;
    }

    public final /* synthetic */ void zze(boolean z) {
        this.zzb |= 8;
        this.zzh = z;
    }
}
