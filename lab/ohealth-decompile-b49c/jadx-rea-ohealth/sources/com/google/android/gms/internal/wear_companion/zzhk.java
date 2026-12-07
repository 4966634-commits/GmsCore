package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzhk extends zzjjo implements zzjlh {
    private static final zzhk zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private boolean zze;
    private String zzf = "";
    private zzjhx zzg = zzjhx.zzb;

    static {
        zzhk zzhkVar = new zzhk();
        zzh = zzhkVar;
        zzjjo.zzaw(zzhk.class, zzhkVar);
    }

    private zzhk() {
    }

    public static zzhj zza() {
        return (zzhj) zzh.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzhi.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzhk();
            case 2:
                return new zzhj(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဈ\u0001\u0003ည\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzhk.class) {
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

    public final /* synthetic */ void zzb(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzc(zzjhx zzjhxVar) {
        this.zzb |= 4;
        this.zzg = zzjhxVar;
    }
}
