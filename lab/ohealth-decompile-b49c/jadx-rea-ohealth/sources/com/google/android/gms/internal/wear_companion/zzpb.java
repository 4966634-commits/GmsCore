package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzpb extends zzjjo implements zzjlh {
    private static final zzpb zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zze = 1;
    private int zzf;
    private zzni zzg;

    static {
        zzpb zzpbVar = new zzpb();
        zzh = zzpbVar;
        zzjjo.zzaw(zzpb.class, zzpbVar);
    }

    private zzpb() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzoz.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzpb();
            case 2:
                return new zzpa(bArr);
            case 3:
                zzpe zzpeVar = zzpe.OK;
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", zzpd.zza, "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzpb.class) {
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
}
