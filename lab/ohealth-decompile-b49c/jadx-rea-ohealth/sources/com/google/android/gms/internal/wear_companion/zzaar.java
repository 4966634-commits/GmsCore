package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaar extends zzjjo implements zzjlh {
    private static final zzaar zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        zzaar zzaarVar = new zzaar();
        zzh = zzaarVar;
        zzjjo.zzaw(zzaar.class, zzaarVar);
    }

    private zzaar() {
    }

    public static zzaar zzd(byte[] bArr) throws zzjkj {
        return (zzaar) zzjjo.zzaI(zzh, bArr);
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaap.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaar();
            case 2:
                return new zzaaq(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaar.class) {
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

    public final String zzc() {
        return this.zzg;
    }
}
