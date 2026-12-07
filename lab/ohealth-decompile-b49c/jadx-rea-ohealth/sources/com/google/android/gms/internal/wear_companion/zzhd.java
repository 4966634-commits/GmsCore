package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzhd extends zzjjo implements zzjlh {
    private static final zzhd zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zzf;
    private String zze = "";
    private String zzg = "";

    static {
        zzhd zzhdVar = new zzhd();
        zzh = zzhdVar;
        zzjjo.zzaw(zzhd.class, zzhdVar);
    }

    private zzhd() {
    }

    public static zzhd zzd(byte[] bArr) throws zzjkj {
        return (zzhd) zzjjo.zzaI(zzh, bArr);
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzhb.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzhd();
            case 2:
                return new zzhc(bArr);
            case 3:
                zzha zzhaVar = zzha.REJECT_REASON_UNKNOWN;
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zze", "zzf", zzgz.zza, "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzhd.class) {
                    try {
                        zzjjjVar = zzi;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzh);
                            zzi = zzjjjVar;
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

    public final zzha zzb() {
        zzha zzhaVarZzb = zzha.zzb(this.zzf);
        return zzhaVarZzb == null ? zzha.REJECT_REASON_UNKNOWN : zzhaVarZzb;
    }

    public final String zzc() {
        return this.zzg;
    }
}
