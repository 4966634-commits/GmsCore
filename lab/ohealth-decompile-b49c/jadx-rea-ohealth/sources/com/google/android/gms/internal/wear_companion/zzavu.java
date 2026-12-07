package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzavu extends zzjjo implements zzjlh {
    private static final zzavu zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzjjr zze;
    private zzjml zzf;
    private zzjml zzg;

    static {
        zzavu zzavuVar = new zzavu();
        zzh = zzavuVar;
        zzjjo.zzaw(zzavu.class, zzavuVar);
    }

    private zzavu() {
    }

    public static zzavt zza() {
        return (zzavt) zzh.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzavs.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzavu();
            case 2:
                return new zzavt(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzavu.class) {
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

    public final /* synthetic */ void zzb(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zze = zzjjrVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzc(zzjml zzjmlVar) {
        zzjmlVar.getClass();
        this.zzf = zzjmlVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzd(zzjml zzjmlVar) {
        zzjmlVar.getClass();
        this.zzg = zzjmlVar;
        this.zzb |= 4;
    }
}
