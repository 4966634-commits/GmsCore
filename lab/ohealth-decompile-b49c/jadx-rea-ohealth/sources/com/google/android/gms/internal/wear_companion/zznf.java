package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zznf extends zzjjo implements zzjlh {
    private static final zznf zzk;
    private static volatile zzjlo zzl;
    private int zzb;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        zznf zznfVar = new zznf();
        zzk = zznfVar;
        zzjjo.zzaw(zznf.class, zznfVar);
    }

    private zznf() {
    }

    public static zznf zzg(byte[] bArr) throws zzjkj {
        return (zznf) zzjjo.zzaI(zzk, bArr);
    }

    public final String zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zznd.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zznf();
            case 2:
                return new zzne(bArr);
            case 3:
                return zzjjo.zzax(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0001\u0002ဈ\u0002\u0003င\u0000\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005", new Object[]{"zzb", "zzf", "zzg", "zze", "zzh", "zzi", "zzj"});
            case 4:
                return zzk;
            case 5:
                zzjlo zzjloVar = zzl;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zznf.class) {
                    try {
                        zzjjjVar = zzl;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzk);
                            zzl = zzjjjVar;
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
        return this.zzg;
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
}
