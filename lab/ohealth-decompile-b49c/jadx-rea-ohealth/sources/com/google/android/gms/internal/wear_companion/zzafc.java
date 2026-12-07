package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzafc extends zzjjo implements zzjlh {
    private static final zzafc zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zze;
    private zzjhx zzf = zzjhx.zzb;
    private String zzg = "";

    static {
        zzafc zzafcVar = new zzafc();
        zzh = zzafcVar;
        zzjjo.zzaw(zzafc.class, zzafcVar);
    }

    private zzafc() {
    }

    public static zzafc zzd(byte[] bArr) throws zzjkj {
        return (zzafc) zzjjo.zzaI(zzh, bArr);
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzafa.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzafc();
            case 2:
                return new zzafb(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001\u0003ለ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzafc.class) {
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

    public final zzjhx zzb() {
        return this.zzf;
    }

    public final String zzc() {
        return this.zzg;
    }
}
