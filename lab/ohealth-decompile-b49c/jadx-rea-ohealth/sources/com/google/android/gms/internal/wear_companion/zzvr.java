package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzvr extends zzjjo implements zzjlh {
    private static final zzvr zzm;
    private static volatile zzjlo zzn;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    static {
        zzvr zzvrVar = new zzvr();
        zzm = zzvrVar;
        zzjjo.zzaw(zzvr.class, zzvrVar);
    }

    private zzvr() {
    }

    public static zzvq zzk() {
        return (zzvq) zzm.zzar();
    }

    public static zzvr zzl() {
        return zzm;
    }

    public final boolean zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzvp.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzvr();
            case 2:
                return new zzvq(bArr);
            case 3:
                return zzjjo.zzax(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzm;
            case 5:
                zzjlo zzjloVar = zzn;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzvr.class) {
                    try {
                        zzjjjVar = zzn;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzm);
                            zzn = zzjjjVar;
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
        return (this.zzb & 32) != 0;
    }

    public final boolean zzh() {
        return this.zzj;
    }

    public final boolean zzi() {
        return this.zzk;
    }

    public final boolean zzj() {
        return this.zzl;
    }

    public final /* synthetic */ void zzm(boolean z) {
        this.zzb |= 1;
        this.zze = true;
    }

    public final /* synthetic */ void zzn(boolean z) {
        this.zzb |= 2;
        this.zzf = true;
    }

    public final /* synthetic */ void zzo(boolean z) {
        this.zzb |= 4;
        this.zzg = true;
    }

    public final /* synthetic */ void zzp(boolean z) {
        this.zzb |= 8;
        this.zzh = true;
    }

    public final /* synthetic */ void zzq(boolean z) {
        this.zzb |= 16;
        this.zzi = true;
    }

    public final /* synthetic */ void zzr(boolean z) {
        this.zzb |= 32;
        this.zzj = true;
    }

    public final /* synthetic */ void zzs(boolean z) {
        this.zzb |= 64;
        this.zzk = true;
    }

    public final /* synthetic */ void zzt(boolean z) {
        this.zzb |= 128;
        this.zzl = true;
    }
}
