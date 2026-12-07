package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzom extends zzjjo implements zzjlh {
    private static final zzom zzm;
    private static volatile zzjlo zzn;
    private int zzb;
    private boolean zzh;
    private zzpq zzi;
    private boolean zzk;
    private boolean zzl;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzj = "";

    static {
        zzom zzomVar = new zzom();
        zzm = zzomVar;
        zzjjo.zzaw(zzom.class, zzomVar);
    }

    private zzom() {
    }

    public static zzol zza() {
        return (zzol) zzm.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzok.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzom();
            case 2:
                return new zzol(bArr);
            case 3:
                return zzjjo.zzax(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဇ\u0003\u0005ဉ\u0004\u0006ဇ\u0007\u0007ဈ\u0005\bဇ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzl", "zzj", "zzk"});
            case 4:
                return zzm;
            case 5:
                zzjlo zzjloVar = zzn;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzom.class) {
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
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void zze(boolean z) {
        this.zzb |= 8;
        this.zzh = z;
    }

    public final /* synthetic */ void zzg(String str) {
        this.zzb |= 32;
        this.zzj = str;
    }

    public final /* synthetic */ void zzh(boolean z) {
        this.zzb |= 64;
        this.zzk = z;
    }
}
