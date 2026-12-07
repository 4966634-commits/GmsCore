package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzwx extends zzjjo implements zzjlh {
    private static final zzwx zzo;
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
        zzwx zzwxVar = new zzwx();
        zzo = zzwxVar;
        zzjjo.zzaw(zzwx.class, zzwxVar);
    }

    private zzwx() {
    }

    public static zzww zzl() {
        return (zzww) zzo.zzar();
    }

    public static zzwx zzm() {
        return zzo;
    }

    public final boolean zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzwv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzwx();
            case 2:
                return new zzww(bArr);
            case 3:
                return zzjjo.zzax(zzo, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\tဇ\b\nဇ\t", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
            case 4:
                return zzo;
            case 5:
                zzjlo zzjloVar = zzp;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzwx.class) {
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

    public final boolean zzb() {
        return this.zzf;
    }

    public final boolean zzc() {
        return this.zzg;
    }

    public final boolean zzd() {
        return this.zzh;
    }

    public final boolean zze() {
        return this.zzi;
    }

    public final boolean zzg() {
        return this.zzj;
    }

    public final boolean zzh() {
        return this.zzk;
    }

    public final boolean zzi() {
        return this.zzl;
    }

    public final boolean zzj() {
        return this.zzm;
    }

    public final boolean zzk() {
        return this.zzn;
    }

    public final /* synthetic */ void zzn(boolean z) {
        this.zzb |= 1;
        this.zze = true;
    }

    public final /* synthetic */ void zzo(boolean z) {
        this.zzb |= 2;
        this.zzf = true;
    }

    public final /* synthetic */ void zzp(boolean z) {
        this.zzb |= 4;
        this.zzg = true;
    }

    public final /* synthetic */ void zzq(boolean z) {
        this.zzb |= 8;
        this.zzh = true;
    }

    public final /* synthetic */ void zzr(boolean z) {
        this.zzb |= 16;
        this.zzi = true;
    }

    public final /* synthetic */ void zzs(boolean z) {
        this.zzb |= 32;
        this.zzj = true;
    }

    public final /* synthetic */ void zzt(boolean z) {
        this.zzb |= 64;
        this.zzk = true;
    }

    public final /* synthetic */ void zzu(boolean z) {
        this.zzb |= 128;
        this.zzl = true;
    }

    public final /* synthetic */ void zzv(boolean z) {
        this.zzb |= 256;
        this.zzm = true;
    }

    public final /* synthetic */ void zzw(boolean z) {
        this.zzb |= 512;
        this.zzn = true;
    }
}
