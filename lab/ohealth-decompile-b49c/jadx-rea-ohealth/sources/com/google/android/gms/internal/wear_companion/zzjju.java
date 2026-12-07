package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjju extends zzjjo implements zzjlh {
    private static final zzjju zze;
    private static volatile zzjlo zzf;
    private long zzb;

    static {
        zzjju zzjjuVar = new zzjju();
        zze = zzjjuVar;
        zzjjo.zzaw(zzjju.class, zzjjuVar);
    }

    private zzjju() {
    }

    public static zzjju zzd() {
        return zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzjjs.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzjju();
            case 2:
                return new zzjjt(bArr);
            case 3:
                return new zzjlt(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0002", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzjju.class) {
                    try {
                        zzjjjVar = zzf;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zze);
                            zzf = zzjjjVar;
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

    public final long zzc() {
        return this.zzb;
    }
}
