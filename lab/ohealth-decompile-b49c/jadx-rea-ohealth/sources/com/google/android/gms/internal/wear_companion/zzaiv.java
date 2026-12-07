package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaiv extends zzjjo implements zzjlh {
    private static final zzaiv zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        zzaiv zzaivVar = new zzaiv();
        zzh = zzaivVar;
        zzjjo.zzaw(zzaiv.class, zzaivVar);
    }

    private zzaiv() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzain.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaiv();
            case 2:
                return new zzaio(bArr);
            case 3:
                int i2 = zzaiu.zza;
                zzjka zzjkaVar = zzait.zza;
                int i3 = zzair.zza;
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဂ\u0002", new Object[]{"zzb", "zze", zzjkaVar, "zzf", zzaiq.zza, "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaiv.class) {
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
