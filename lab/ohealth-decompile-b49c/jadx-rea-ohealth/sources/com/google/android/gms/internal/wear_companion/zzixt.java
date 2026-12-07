package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzixt extends zzjjo implements zzjlh {
    private static final zzixt zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private boolean zze;
    private int zzf;
    private boolean zzg;
    private int zzh;
    private int zzi;

    static {
        zzixt zzixtVar = new zzixt();
        zzj = zzixtVar;
        zzjjo.zzaw(zzixt.class, zzixtVar);
    }

    private zzixt() {
    }

    public static zzixj zza() {
        return (zzixj) zzj.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzitv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzixt();
            case 2:
                return new zzixj(bArr);
            case 3:
                zzixs zzixsVar = zzixs.NETWORK_TYPE_UNKNOWN;
                zzjka zzjkaVar = zzixr.zza;
                zzixp zzixpVar = zzixp.NETWORK_FAILURE_UNKNOWN;
                zzjka zzjkaVar2 = zzixo.zza;
                zzixm zzixmVar = zzixm.DEST_ADDRESS_TYPE_UNKNOWN;
                return zzjjo.zzax(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005᠌\u0004", new Object[]{"zzb", "zze", "zzf", zzjkaVar, "zzg", "zzh", zzjkaVar2, "zzi", zzixl.zza});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzixt.class) {
                    try {
                        zzjjjVar = zzk;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzj);
                            zzk = zzjjjVar;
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

    public final /* synthetic */ void zzc(zzixs zzixsVar) {
        this.zzf = zzixsVar.zza();
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzd(boolean z) {
        this.zzb |= 4;
        this.zzg = z;
    }

    public final /* synthetic */ void zze(zzixp zzixpVar) {
        this.zzh = zzixpVar.zza();
        this.zzb |= 8;
    }

    public final /* synthetic */ void zzg(zzixm zzixmVar) {
        this.zzi = zzixmVar.zza();
        this.zzb |= 16;
    }
}
