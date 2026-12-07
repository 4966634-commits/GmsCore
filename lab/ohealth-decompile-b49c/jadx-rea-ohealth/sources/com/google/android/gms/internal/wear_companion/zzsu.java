package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzsu extends zzjjo implements zzjlh {
    private static final zzsu zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private zzsl zzg;

    static {
        zzsu zzsuVar = new zzsu();
        zzh = zzsuVar;
        zzjjo.zzaw(zzsu.class, zzsuVar);
    }

    private zzsu() {
    }

    public static zzst zza() {
        return (zzst) zzh.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzss.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzsu();
            case 2:
                return new zzst(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzsu.class) {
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

    public final /* synthetic */ void zzb(boolean z) {
        this.zzb |= 1;
        this.zze = z;
    }

    public final /* synthetic */ void zzc(boolean z) {
        this.zzb |= 2;
        this.zzf = z;
    }

    public final /* synthetic */ void zzd(zzsl zzslVar) {
        zzslVar.getClass();
        this.zzg = zzslVar;
        this.zzb |= 4;
    }
}
