package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzivh extends zzjjo implements zzjlh {
    private static final zzivh zzn;
    private static volatile zzjlo zzo;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzh;
    private int zzi;
    private int zzj;
    private zzivm zzl;
    private zziva zzm;
    private String zzg = "";
    private String zzk = "";

    static {
        zzivh zzivhVar = new zzivh();
        zzn = zzivhVar;
        zzjjo.zzaw(zzivh.class, zzivhVar);
    }

    private zzivh() {
    }

    public static zzius zza() {
        return (zzius) zzn.zzar();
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
                return new zzivh();
            case 2:
                return new zzius(bArr);
            case 3:
                int i2 = zzivg.zza;
                zzjka zzjkaVar = zzivf.zza;
                int i3 = zziuv.zza;
                zzjka zzjkaVar2 = zziuu.zza;
                int i4 = zzivd.zza;
                return zzjjo.zzax(zzn, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဈ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007ဈ\u0006\bဉ\u0007\tဉ\b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", zzjkaVar, "zzi", zzjkaVar2, "zzj", zzivc.zza, "zzk", "zzl", "zzm"});
            case 4:
                return zzn;
            case 5:
                zzjlo zzjloVar = zzo;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzivh.class) {
                    try {
                        zzjjjVar = zzo;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzn);
                            zzo = zzjjjVar;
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

    public final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void zzd(zzivm zzivmVar) {
        zzivmVar.getClass();
        this.zzl = zzivmVar;
        this.zzb |= 128;
    }

    public final /* synthetic */ void zze(zziva zzivaVar) {
        zzivaVar.getClass();
        this.zzm = zzivaVar;
        this.zzb |= 256;
    }

    public final /* synthetic */ void zzh(int i) {
        this.zzh = zzivg.zza(i);
        this.zzb |= 8;
    }

    public final /* synthetic */ void zzi(int i) {
        this.zzi = zziuv.zza(i);
        this.zzb |= 16;
    }

    public final /* synthetic */ void zzj(int i) {
        this.zzj = zzivd.zza(i);
        this.zzb |= 32;
    }
}
