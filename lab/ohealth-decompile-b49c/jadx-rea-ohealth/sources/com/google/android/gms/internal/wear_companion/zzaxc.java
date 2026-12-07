package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaxc extends zzjjo implements zzjlh {
    private static final zzaxc zze;
    private static volatile zzjlo zzf;
    private zzjhx zzb = zzjhx.zzb;

    static {
        zzaxc zzaxcVar = new zzaxc();
        zze = zzaxcVar;
        zzjjo.zzaw(zzaxc.class, zzaxcVar);
    }

    private zzaxc() {
    }

    public static zzaxc zzb() {
        return zze;
    }

    public final zzjhx zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaxa.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaxc();
            case 2:
                return new zzaxb(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002\n", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaxc.class) {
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
}
