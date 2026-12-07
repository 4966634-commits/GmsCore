package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjw extends zzjjo implements zzjlh {
    private static final zzjw zzn;
    private static volatile zzjlo zzo;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";
    private String zzm = "";

    static {
        zzjw zzjwVar = new zzjw();
        zzn = zzjwVar;
        zzjjo.zzaw(zzjw.class, zzjwVar);
    }

    private zzjw() {
    }

    public static zzjv zzt() {
        return (zzjv) zzn.zzar();
    }

    public static zzjw zzu() {
        return zzn;
    }

    public final /* synthetic */ void zzA(String str) {
        str.getClass();
        this.zzb |= 32;
        this.zzj = str;
    }

    public final /* synthetic */ void zzB(String str) {
        str.getClass();
        this.zzb |= 64;
        this.zzk = str;
    }

    public final /* synthetic */ void zzC(String str) {
        str.getClass();
        this.zzb |= 128;
        this.zzl = str;
    }

    public final /* synthetic */ void zzD(String str) {
        str.getClass();
        this.zzb |= 256;
        this.zzm = str;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzju.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzjw();
            case 2:
                return new zzjv(bArr);
            case 3:
                return zzjjo.zzax(zzn, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzn;
            case 5:
                zzjlo zzjloVar = zzo;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzjw.class) {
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

    public final String zzb() {
        return this.zze;
    }

    public final boolean zzc() {
        return (this.zzb & 2) != 0;
    }

    public final String zzd() {
        return this.zzf;
    }

    public final boolean zze() {
        return (this.zzb & 4) != 0;
    }

    public final String zzg() {
        return this.zzg;
    }

    public final boolean zzh() {
        return (this.zzb & 8) != 0;
    }

    public final String zzi() {
        return this.zzh;
    }

    public final boolean zzj() {
        return (this.zzb & 16) != 0;
    }

    public final String zzk() {
        return this.zzi;
    }

    public final boolean zzl() {
        return (this.zzb & 32) != 0;
    }

    public final String zzm() {
        return this.zzj;
    }

    public final boolean zzn() {
        return (this.zzb & 64) != 0;
    }

    public final String zzo() {
        return this.zzk;
    }

    public final boolean zzp() {
        return (this.zzb & 128) != 0;
    }

    public final String zzq() {
        return this.zzl;
    }

    public final boolean zzr() {
        return (this.zzb & 256) != 0;
    }

    public final String zzs() {
        return this.zzm;
    }

    public final /* synthetic */ void zzv(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzw(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzx(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void zzy(String str) {
        str.getClass();
        this.zzb |= 8;
        this.zzh = str;
    }

    public final /* synthetic */ void zzz(String str) {
        str.getClass();
        this.zzb |= 16;
        this.zzi = str;
    }
}
