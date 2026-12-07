package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzddz extends zzjjo implements zzjlh {
    private static final zzddz zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    static {
        zzddz zzddzVar = new zzddz();
        zzh = zzddzVar;
        zzjjo.zzaw(zzddz.class, zzddzVar);
    }

    private zzddz() {
    }

    public static zzddz zzc() {
        return zzh;
    }

    public final zzddy zza() {
        zzddy zzddyVarZzb = zzddy.zzb(this.zze);
        return zzddyVarZzb == null ? zzddy.UNKNOWN_FAILURE : zzddyVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzddu.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzddz();
            case 2:
                return new zzddv(bArr);
            case 3:
                zzddy zzddyVar = zzddy.UNKNOWN_FAILURE;
                return zzjjo.zzax(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zze", zzddx.zza, "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzddz.class) {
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

    public final String zzb() {
        return this.zzf;
    }
}
