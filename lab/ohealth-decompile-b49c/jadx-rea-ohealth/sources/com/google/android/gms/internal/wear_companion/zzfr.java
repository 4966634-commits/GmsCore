package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzfr extends zzjjo implements zzjlh {
    private static final zzfr zzw;
    private static volatile zzjlo zzx;
    private int zzb;
    private int zzh;
    private int zzj;
    private int zzk;
    private int zzl;
    private zzgj zzm;
    private long zzn;
    private int zzo;
    private long zzp;
    private zzhk zzt;
    private int zze = -1;
    private String zzf = "";
    private String zzg = "";
    private String zzi = "";
    private String zzq = "";
    private int zzr = -1;
    private boolean zzs = true;
    private zzjhx zzu = zzjhx.zzb;
    private int zzv = -1;

    static {
        zzfr zzfrVar = new zzfr();
        zzw = zzfrVar;
        zzjjo.zzaw(zzfr.class, zzfrVar);
    }

    private zzfr() {
    }

    public static zzfq zza() {
        return (zzfq) zzw.zzar();
    }

    public static zzfr zzb() {
        return zzw;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzfp.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzfr();
            case 2:
                return new zzfq(bArr);
            case 3:
                zzhg zzhgVar = zzhg.STATE_UNKNOWN;
                zzjka zzjkaVar = zzhf.zza;
                zzgx zzgxVar = zzgx.PRESENTATION_UNDEFINED;
                zzjka zzjkaVar2 = zzgw.zza;
                zzfy zzfyVar = zzfy.DIRECTION_UNKNOWN;
                zzjka zzjkaVar3 = zzfx.zza;
                int i2 = zzfo.zza;
                return zzjjo.zzax(zzw, "\u0001\u0012\u0000\u0001\u0001\u0012\u0012\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004᠌\u0003\u0005ဈ\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\nဂ\t\u000bင\n\fဂ\u000b\rဈ\f\u000e᠌\r\u000fဇ\u000e\u0010ဉ\u000f\u0011ည\u0010\u0012᠌\u0011", new Object[]{"zzb", "zze", zzjkaVar, "zzf", "zzg", "zzh", zzjkaVar2, "zzi", "zzj", zzjkaVar2, "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", zzjkaVar3, "zzs", "zzt", "zzu", "zzv", zzfn.zza});
            case 4:
                return zzw;
            case 5:
                zzjlo zzjloVar = zzx;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzfr.class) {
                    try {
                        zzjjjVar = zzx;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzw);
                            zzx = zzjjjVar;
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

    public final /* synthetic */ void zzc(zzhg zzhgVar) {
        this.zze = zzhgVar.zza();
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zze(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void zzg(zzgx zzgxVar) {
        this.zzh = zzgxVar.zza();
        this.zzb |= 8;
    }

    public final /* synthetic */ void zzh(String str) {
        this.zzb |= 16;
        this.zzi = str;
    }

    public final /* synthetic */ void zzi(zzgx zzgxVar) {
        this.zzj = zzgxVar.zza();
        this.zzb |= 32;
    }

    public final /* synthetic */ void zzj(int i) {
        this.zzb |= 64;
        this.zzk = i;
    }

    public final /* synthetic */ void zzk(int i) {
        this.zzb |= 128;
        this.zzl = i;
    }

    public final /* synthetic */ void zzl(zzgj zzgjVar) {
        zzgjVar.getClass();
        this.zzm = zzgjVar;
        this.zzb |= 256;
    }

    public final /* synthetic */ void zzm(long j) {
        this.zzb |= 512;
        this.zzn = j;
    }

    public final /* synthetic */ void zzn(int i) {
        this.zzb |= 1024;
        this.zzo = i;
    }

    public final /* synthetic */ void zzo(long j) {
        this.zzb |= 2048;
        this.zzp = j;
    }

    public final /* synthetic */ void zzp(String str) {
        this.zzb |= 4096;
        this.zzq = str;
    }

    public final /* synthetic */ void zzq(zzfy zzfyVar) {
        this.zzr = zzfyVar.zza();
        this.zzb |= 8192;
    }

    public final /* synthetic */ void zzr(boolean z) {
        this.zzb |= 16384;
        this.zzs = true;
    }

    public final /* synthetic */ void zzs(zzhk zzhkVar) {
        zzhkVar.getClass();
        this.zzt = zzhkVar;
        this.zzb |= 32768;
    }

    public final /* synthetic */ void zzt(zzjhx zzjhxVar) {
        this.zzb |= 65536;
        this.zzu = zzjhxVar;
    }
}
