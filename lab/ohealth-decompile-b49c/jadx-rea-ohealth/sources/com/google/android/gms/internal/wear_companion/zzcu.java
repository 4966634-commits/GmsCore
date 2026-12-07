package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzcu extends zzjjo implements zzjlh {
    private static final zzcu zzo;
    private static volatile zzjlo zzp;
    private int zzb;
    private Object zzf;
    private Object zzh;
    private zzdg zzi;
    private zzjmq zzj;
    private int zzk;
    private int zzm;
    private zzdl zzn;
    private int zze = 0;
    private int zzg = 0;
    private String zzl = "";

    static {
        zzcu zzcuVar = new zzcu();
        zzo = zzcuVar;
        zzjjo.zzaw(zzcu.class, zzcuVar);
    }

    private zzcu() {
    }

    public static zzcl zza() {
        return (zzcl) zzo.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzch.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzcu();
            case 2:
                return new zzcl(bArr);
            case 3:
                zzco zzcoVar = zzco.EVENT_TYPE_UNSPECIFIED;
                zzjka zzjkaVar = zzcn.zza;
                zzck zzckVar = zzck.ACTION_UNSPECIFIED;
                zzjka zzjkaVar2 = zzcj.zza;
                int i2 = zzcr.zza;
                return zzjjo.zzax(zzo, "\u0001\n\u0002\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u083f\u0000\u0004᠌\u0002\u0005;\u0001\u0006<\u0000\u0007᠌\u0004\bဈ\u0003\tဉ\u0005\n;\u0001", new Object[]{"zzf", "zze", "zzh", "zzg", "zzb", "zzi", "zzj", zzjkaVar, "zzk", zzjkaVar2, zzct.class, "zzm", zzcq.zza, "zzl", "zzn"});
            case 4:
                return zzo;
            case 5:
                zzjlo zzjloVar = zzp;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzcu.class) {
                    try {
                        zzjjjVar = zzp;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzo);
                            zzp = zzjjjVar;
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

    public final /* synthetic */ void zzb(zzdg zzdgVar) {
        zzdgVar.getClass();
        this.zzi = zzdgVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzc(zzjmq zzjmqVar) {
        zzjmqVar.getClass();
        this.zzj = zzjmqVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzd(zzco zzcoVar) {
        this.zzf = Integer.valueOf(zzcoVar.zza());
        this.zze = 3;
    }

    public final /* synthetic */ void zze(zzct zzctVar) {
        zzctVar.getClass();
        this.zzf = zzctVar;
        this.zze = 6;
    }

    public final /* synthetic */ void zzg(zzck zzckVar) {
        this.zzk = zzckVar.zza();
        this.zzb |= 4;
    }
}
