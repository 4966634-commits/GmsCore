package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbo extends zzjjo implements zzjlh {
    private static final zzbo zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private int zze;
    private long zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        zzbo zzboVar = new zzbo();
        zzj = zzboVar;
        zzjjo.zzaw(zzbo.class, zzboVar);
    }

    private zzbo() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbm.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbo();
            case 2:
                return new zzbn(bArr);
            case 3:
                return zzjjo.zzax(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဈ\u0003\u0005င\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbo.class) {
                    try {
                        zzjjjVar = zzk;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzj);
                            zzk = zzjjjVar;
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
}
