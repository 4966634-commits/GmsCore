package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbby extends zzjjo implements zzjlh {
    private static final zzbby zzf;
    private static volatile zzjlo zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzbby zzbbyVar = new zzbby();
        zzf = zzbbyVar;
        zzjjo.zzaw(zzbby.class, zzbbyVar);
    }

    private zzbby() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbbt.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbby();
            case 2:
                return new zzbbu(bArr);
            case 3:
                int i2 = zzbbx.zza;
                zzjka zzjkaVar = zzbbw.zza;
                int i3 = zzbcb.zza;
                return zzjjo.zzax(zzf, "\u0001\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u083f\u0000\u0002\u083f\u0000", new Object[]{"zze", "zzb", zzjkaVar, zzbca.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbby.class) {
                    try {
                        zzjjjVar = zzg;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzf);
                            zzg = zzjjjVar;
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
