package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zziye extends zzjjo implements zzjlh {
    private static final zziye zzq;
    private static volatile zzjlo zzr;
    private int zzb;
    private long zze;
    private int zzf;
    private int zzk;
    private int zzm;
    private int zzn;
    private int zzo;
    private long zzp;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzl = "";

    static {
        zziye zziyeVar = new zziye();
        zzq = zziyeVar;
        zzjjo.zzaw(zziye.class, zziyeVar);
    }

    private zziye() {
    }

    public static zzixx zzh() {
        return (zzixx) zzq.zzar();
    }

    public static zziye zzi() {
        return zzq;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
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
                return new zziye();
            case 2:
                return new zzixx(bArr);
            case 3:
                zzjka zzjkaVarZza = zzjos.zza();
                zziyd zziydVar = zziyd.DEFAULT;
                zzjka zzjkaVar = zziyc.zza;
                int i2 = zzixw.zza;
                zzjka zzjkaVar2 = zzixv.zza;
                int i3 = zziya.zza;
                return zzjjo.zzax(zzq, "\u0004\f\u0000\u0001\u0001\f\f\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007င\u0006\bဈ\u0007\t᠌\b\n᠌\t\u000b᠌\n\fဂ\u000b", new Object[]{"zzb", "zze", "zzf", zzjkaVarZza, "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", zzjkaVar, "zzn", zzjkaVar2, "zzo", zzixz.zza, "zzp"});
            case 4:
                return zzq;
            case 5:
                zzjlo zzjloVar = zzr;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zziye.class) {
                    try {
                        zzjjjVar = zzr;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzq);
                            zzr = zzjjjVar;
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

    public final long zzb() {
        return this.zze;
    }

    public final String zzc() {
        return this.zzh;
    }

    public final String zzd() {
        return this.zzi;
    }

    public final String zze() {
        return this.zzj;
    }

    public final int zzg() {
        return this.zzk;
    }

    public final /* synthetic */ void zzj(long j) {
        this.zzb |= 1;
        this.zze = j;
    }

    public final /* synthetic */ void zzk(String str) {
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void zzl(String str) {
        str.getClass();
        this.zzb |= 8;
        this.zzh = str;
    }

    public final /* synthetic */ void zzm(String str) {
        str.getClass();
        this.zzb |= 16;
        this.zzi = str;
    }

    public final /* synthetic */ void zzn(String str) {
        str.getClass();
        this.zzb |= 32;
        this.zzj = str;
    }

    public final /* synthetic */ void zzo(int i) {
        this.zzb |= 64;
        this.zzk = i;
    }

    public final /* synthetic */ void zzp(String str) {
        this.zzb |= 128;
        this.zzl = str;
    }

    public final /* synthetic */ void zzq(zziyd zziydVar) {
        this.zzm = zziydVar.zza();
        this.zzb |= 256;
    }

    public final /* synthetic */ void zzr(long j) {
        this.zzb |= 2048;
        this.zzp = j;
    }

    public final /* synthetic */ void zzt(int i) {
        this.zzo = zziya.zza(i);
        this.zzb |= 1024;
    }
}
