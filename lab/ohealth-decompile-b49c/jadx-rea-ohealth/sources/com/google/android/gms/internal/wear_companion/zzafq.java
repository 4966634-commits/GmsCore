package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzafq extends zzjjo implements zzjlh {
    private static final zzafq zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private String zze = "";
    private String zzf = "";

    static {
        zzafq zzafqVar = new zzafq();
        zzg = zzafqVar;
        zzjjo.zzaw(zzafq.class, zzafqVar);
    }

    private zzafq() {
    }

    public static zzafq zzc(zzjhx zzjhxVar) throws zzjkj {
        return (zzafq) zzjjo.zzaH(zzg, zzjhxVar);
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzafo.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzafq();
            case 2:
                return new zzafp(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzafq.class) {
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

    public final String zzb() {
        return this.zzf;
    }
}
