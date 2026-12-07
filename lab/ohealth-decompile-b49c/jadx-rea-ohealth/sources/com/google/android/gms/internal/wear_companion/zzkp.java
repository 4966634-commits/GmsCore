package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzkp extends zzjjo implements zzjlh {
    private static final zzkp zzo;
    private static volatile zzjlo zzp;
    private int zzb;
    private int zzf;
    private String zze = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";
    private String zzm = "";
    private String zzn = "";

    static {
        zzkp zzkpVar = new zzkp();
        zzo = zzkpVar;
        zzjjo.zzaw(zzkp.class, zzkpVar);
    }

    private zzkp() {
    }

    public static zzko zzu() {
        return (zzko) zzo.zzar();
    }

    public static zzkp zzv() {
        return zzo;
    }

    public final /* synthetic */ void zzA(String str) {
        str.getClass();
        this.zzb |= 16;
        this.zzi = str;
    }

    public final /* synthetic */ void zzB(String str) {
        str.getClass();
        this.zzb |= 32;
        this.zzj = str;
    }

    public final /* synthetic */ void zzC(String str) {
        str.getClass();
        this.zzb |= 64;
        this.zzk = str;
    }

    public final /* synthetic */ void zzD(String str) {
        str.getClass();
        this.zzb |= 128;
        this.zzl = str;
    }

    public final /* synthetic */ void zzE(String str) {
        str.getClass();
        this.zzb |= 256;
        this.zzm = str;
    }

    public final /* synthetic */ void zzF(String str) {
        str.getClass();
        this.zzb |= 512;
        this.zzn = str;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzkn.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzkp();
            case 2:
                return new zzko(bArr);
            case 3:
                return zzjjo.zzax(zzo, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b\nဈ\t", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
            case 4:
                return zzo;
            case 5:
                zzjlo zzjloVar = zzp;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzkp.class) {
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

    public final String zzb() {
        return this.zze;
    }

    public final int zzc() {
        return this.zzf;
    }

    public final boolean zzd() {
        return (this.zzb & 4) != 0;
    }

    public final String zze() {
        return this.zzg;
    }

    public final boolean zzg() {
        return (this.zzb & 8) != 0;
    }

    public final String zzh() {
        return this.zzh;
    }

    public final boolean zzi() {
        return (this.zzb & 16) != 0;
    }

    public final String zzj() {
        return this.zzi;
    }

    public final boolean zzk() {
        return (this.zzb & 32) != 0;
    }

    public final String zzl() {
        return this.zzj;
    }

    public final boolean zzm() {
        return (this.zzb & 64) != 0;
    }

    public final String zzn() {
        return this.zzk;
    }

    public final boolean zzo() {
        return (this.zzb & 128) != 0;
    }

    public final String zzp() {
        return this.zzl;
    }

    public final boolean zzq() {
        return (this.zzb & 256) != 0;
    }

    public final String zzr() {
        return this.zzm;
    }

    public final boolean zzs() {
        return (this.zzb & 512) != 0;
    }

    public final String zzt() {
        return this.zzn;
    }

    public final /* synthetic */ void zzw(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzx(int i) {
        this.zzb |= 2;
        this.zzf = i;
    }

    public final /* synthetic */ void zzy(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void zzz(String str) {
        str.getClass();
        this.zzb |= 8;
        this.zzh = str;
    }
}
