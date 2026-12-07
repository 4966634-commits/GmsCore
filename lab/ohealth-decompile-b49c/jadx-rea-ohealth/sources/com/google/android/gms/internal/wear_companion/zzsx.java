package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzsx extends zzjjo implements zzjlh {
    private static final zzsx zzC;
    private static volatile zzjlo zzD;
    private boolean zzA;
    private zzus zzB;
    private int zzb;
    private zztk zzg;
    private zzub zzk;
    private boolean zzl;
    private int zzm;
    private zzwo zzn;
    private float zzo;
    private int zzp;
    private zzsl zzq;
    private zzsr zzr;
    private zzsh zzs;
    private zzso zzt;
    private boolean zzu;
    private boolean zzv;
    private boolean zzw;
    private zzvh zzx;
    private int zzy;
    private zzvz zzz;
    private String zze = "";
    private String zzf = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        zzsx zzsxVar = new zzsx();
        zzC = zzsxVar;
        zzjjo.zzaw(zzsx.class, zzsxVar);
    }

    private zzsx() {
    }

    public static zzsw zza() {
        return (zzsw) zzC.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzsv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzsx();
            case 2:
                return new zzsw(bArr);
            case 3:
                zzwr zzwrVar = zzwr.STATE_UNSPECIFIED;
                zzjka zzjkaVar = zzwq.zza;
                zzwu zzwuVar = zzwu.PLAYBACK_TYPE_UNSPECIFIED;
                return zzjjo.zzax(zzC, "\u0001\u0018\u0000\u0001\u0001\u0018\u0018\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဉ\u0006\bဇ\u0007\t᠌\b\nဉ\t\u000bခ\n\fင\u000b\rဉ\f\u000eဉ\r\u000fဉ\u000e\u0010ဉ\u000f\u0011ဇ\u0010\u0012ဇ\u0011\u0013ဇ\u0012\u0014ဉ\u0013\u0015᠌\u0014\u0016ဉ\u0015\u0017ဇ\u0016\u0018ဉ\u0017", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", zzjkaVar, "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", zzwt.zza, "zzz", "zzA", "zzB"});
            case 4:
                return zzC;
            case 5:
                zzjlo zzjloVar = zzD;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzsx.class) {
                    try {
                        zzjjjVar = zzD;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzC);
                            zzD = zzjjjVar;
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

    public final /* synthetic */ void zzb(String str) {
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzc(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzd(zztk zztkVar) {
        this.zzg = zztkVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void zze(String str) {
        this.zzb |= 8;
        this.zzh = str;
    }

    public final /* synthetic */ void zzg(String str) {
        str.getClass();
        this.zzb |= 16;
        this.zzi = str;
    }

    public final /* synthetic */ void zzh(String str) {
        str.getClass();
        this.zzb |= 32;
        this.zzj = str;
    }

    public final /* synthetic */ void zzi(zzub zzubVar) {
        this.zzk = zzubVar;
        this.zzb |= 64;
    }

    public final /* synthetic */ void zzj(boolean z) {
        this.zzb |= 128;
        this.zzl = z;
    }

    public final /* synthetic */ void zzk(zzwr zzwrVar) {
        this.zzm = zzwrVar.zza();
        this.zzb |= 256;
    }

    public final /* synthetic */ void zzl(zzwo zzwoVar) {
        this.zzn = zzwoVar;
        this.zzb |= 512;
    }

    public final /* synthetic */ void zzm(float f) {
        this.zzb |= 1024;
        this.zzo = f;
    }

    public final /* synthetic */ void zzn(int i) {
        this.zzb |= 2048;
        this.zzp = i;
    }

    public final /* synthetic */ void zzo(zzsl zzslVar) {
        zzslVar.getClass();
        this.zzq = zzslVar;
        this.zzb |= 4096;
    }

    public final /* synthetic */ void zzp(zzsr zzsrVar) {
        zzsrVar.getClass();
        this.zzr = zzsrVar;
        this.zzb |= 8192;
    }

    public final /* synthetic */ void zzq(zzsh zzshVar) {
        zzshVar.getClass();
        this.zzs = zzshVar;
        this.zzb |= 16384;
    }

    public final /* synthetic */ void zzr(zzso zzsoVar) {
        zzsoVar.getClass();
        this.zzt = zzsoVar;
        this.zzb |= 32768;
    }

    public final /* synthetic */ void zzs(boolean z) {
        this.zzb |= 65536;
        this.zzu = z;
    }

    public final /* synthetic */ void zzt(boolean z) {
        this.zzb |= 131072;
        this.zzv = z;
    }

    public final /* synthetic */ void zzu(boolean z) {
        this.zzb |= 262144;
        this.zzw = z;
    }

    public final /* synthetic */ void zzv(zzvh zzvhVar) {
        this.zzx = zzvhVar;
        this.zzb |= 524288;
    }

    public final /* synthetic */ void zzw(zzvz zzvzVar) {
        zzvzVar.getClass();
        this.zzz = zzvzVar;
        this.zzb |= 2097152;
    }

    public final /* synthetic */ void zzx(boolean z) {
        this.zzb |= 4194304;
        this.zzA = z;
    }

    public final /* synthetic */ void zzy(zzus zzusVar) {
        zzusVar.getClass();
        this.zzB = zzusVar;
        this.zzb |= 8388608;
    }
}
