package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzkj extends zzjjo implements zzjlh {
    private static final zzkj zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        zzkj zzkjVar = new zzkj();
        zzi = zzkjVar;
        zzjjo.zzaw(zzkj.class, zzkjVar);
    }

    private zzkj() {
    }

    public static zzki zzi() {
        return (zzki) zzi.zzar();
    }

    public static zzkj zzj() {
        return zzi;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzkh.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzkj();
            case 2:
                return new zzki(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzkj.class) {
                    try {
                        zzjjjVar = zzj;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzi);
                            zzj = zzjjjVar;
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
        return (this.zzb & 2) != 0;
    }

    public final String zzc() {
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

    public final /* synthetic */ void zzk(int i) {
        this.zzb |= 1;
        this.zze = i;
    }

    public final /* synthetic */ void zzl(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzm(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void zzn(String str) {
        str.getClass();
        this.zzb |= 8;
        this.zzh = str;
    }
}
