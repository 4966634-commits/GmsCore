package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzizh extends zzjjo implements zzjlh {
    private static final zzizh zzk;
    private static volatile zzjlo zzl;
    private int zzb;
    private int zzg;
    private long zzi;
    private int zzj;
    private String zze = "";
    private String zzf = "";
    private String zzh = "";

    static {
        zzizh zzizhVar = new zzizh();
        zzk = zzizhVar;
        zzjjo.zzaw(zzizh.class, zzizhVar);
    }

    private zzizh() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzitv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzizh();
            case 2:
                return new zzizg(bArr);
            case 3:
                return zzjjo.zzax(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004ဈ\u0003\u0005ဂ\u0004\u0006င\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzk;
            case 5:
                zzjlo zzjloVar = zzl;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzizh.class) {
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
}
