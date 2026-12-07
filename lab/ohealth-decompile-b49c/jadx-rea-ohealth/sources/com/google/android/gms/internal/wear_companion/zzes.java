package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzes extends zzjjo implements zzjlh {
    private static final zzes zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzes zzesVar = new zzes();
        zzf = zzesVar;
        zzjjo.zzaw(zzes.class, zzesVar);
    }

    private zzes() {
    }

    public static zzes zzb(byte[] bArr) throws zzjkj {
        return (zzes) zzjjo.zzaI(zzf, bArr);
    }

    public final zzep zza() {
        zzep zzepVarZzb = zzep.zzb(this.zze);
        return zzepVarZzb == null ? zzep.ERROR_CODE_ANOTHER_BUGREPORT_IN_PROGRESS : zzepVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzeq.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzes();
            case 2:
                return new zzer(bArr);
            case 3:
                zzep zzepVar = zzep.ERROR_CODE_ANOTHER_BUGREPORT_IN_PROGRESS;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzeo.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzes.class) {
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
