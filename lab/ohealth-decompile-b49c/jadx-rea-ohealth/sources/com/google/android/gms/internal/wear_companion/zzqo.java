package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzqo extends zzjjo implements zzjlh {
    private static final zzqo zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzqr zze;
    private String zzf = "";

    static {
        zzqo zzqoVar = new zzqo();
        zzg = zzqoVar;
        zzjjo.zzaw(zzqo.class, zzqoVar);
    }

    private zzqo() {
    }

    public static zzqo zzb(byte[] bArr) throws zzjkj {
        return (zzqo) zzjjo.zzaI(zzg, bArr);
    }

    public final String zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzqm.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzqo();
            case 2:
                return new zzqn(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ለ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzqo.class) {
                    try {
                        zzjjjVar = zzh;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzg);
                            zzh = zzjjjVar;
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
