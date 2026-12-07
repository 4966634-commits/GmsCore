package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzsl extends zzjjo implements zzjlh {
    private static final zzsl zzm;
    private static volatile zzjlo zzn;
    private int zzb;
    private zzjiq zzi;
    private zztn zzk;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzj = "";
    private String zzl = "";

    static {
        zzsl zzslVar = new zzsl();
        zzm = zzslVar;
        zzjjo.zzaw(zzsl.class, zzslVar);
    }

    private zzsl() {
    }

    public static zzsk zza() {
        return (zzsk) zzm.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzsj.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzsl();
            case 2:
                return new zzsk(bArr);
            case 3:
                return zzjjo.zzax(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဉ\u0004\u0006ဈ\u0005\u0007ဉ\u0006\bဈ\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzm;
            case 5:
                zzjlo zzjloVar = zzn;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzsl.class) {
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

    public final /* synthetic */ void zzb(String str) {
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzc(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzd(String str) {
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void zze(String str) {
        this.zzb |= 8;
        this.zzh = str;
    }

    public final /* synthetic */ void zzg(zzjiq zzjiqVar) {
        this.zzi = zzjiqVar;
        this.zzb |= 16;
    }

    public final /* synthetic */ void zzh(String str) {
        str.getClass();
        this.zzb |= 32;
        this.zzj = str;
    }

    public final /* synthetic */ void zzi(zztn zztnVar) {
        this.zzk = zztnVar;
        this.zzb |= 64;
    }

    public final /* synthetic */ void zzj(String str) {
        this.zzb |= 128;
        this.zzl = str;
    }
}
