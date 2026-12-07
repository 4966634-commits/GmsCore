package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzso extends zzjjo implements zzjlh {
    private static final zzso zzo;
    private static volatile zzjlo zzp;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;

    static {
        zzso zzsoVar = new zzso();
        zzo = zzsoVar;
        zzjjo.zzaw(zzso.class, zzsoVar);
    }

    private zzso() {
    }

    public static zzsn zza() {
        return (zzsn) zzo.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzsm.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzso();
            case 2:
                return new zzsn(bArr);
            case 3:
                return zzjjo.zzax(zzo, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\tဇ\b\nဇ\t", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
            case 4:
                return zzo;
            case 5:
                zzjlo zzjloVar = zzp;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzso.class) {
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

    public final /* synthetic */ void zzb(boolean z) {
        this.zzb |= 1;
        this.zze = z;
    }

    public final /* synthetic */ void zzc(boolean z) {
        this.zzb |= 2;
        this.zzf = z;
    }

    public final /* synthetic */ void zzd(boolean z) {
        this.zzb |= 4;
        this.zzg = z;
    }

    public final /* synthetic */ void zze(boolean z) {
        this.zzb |= 8;
        this.zzh = z;
    }

    public final /* synthetic */ void zzg(boolean z) {
        this.zzb |= 16;
        this.zzi = z;
    }

    public final /* synthetic */ void zzh(boolean z) {
        this.zzb |= 32;
        this.zzj = z;
    }

    public final /* synthetic */ void zzi(boolean z) {
        this.zzb |= 64;
        this.zzk = z;
    }

    public final /* synthetic */ void zzj(boolean z) {
        this.zzb |= 128;
        this.zzl = z;
    }

    public final /* synthetic */ void zzk(boolean z) {
        this.zzb |= 256;
        this.zzm = z;
    }

    public final /* synthetic */ void zzl(boolean z) {
        this.zzb |= 512;
        this.zzn = z;
    }
}
