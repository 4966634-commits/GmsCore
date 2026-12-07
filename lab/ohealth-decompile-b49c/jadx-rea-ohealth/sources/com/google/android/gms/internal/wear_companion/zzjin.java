package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjin extends zzjjo implements zzjlh {
    private static final zzjin zze;
    private static volatile zzjlo zzf;
    private double zzb;

    static {
        zzjin zzjinVar = new zzjin();
        zze = zzjinVar;
        zzjjo.zzaw(zzjin.class, zzjinVar);
    }

    private zzjin() {
    }

    public static zzjin zzd() {
        return zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzjil.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzjin();
            case 2:
                return new zzjim(bArr);
            case 3:
                return new zzjlt(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzjin.class) {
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

    public final double zzc() {
        return this.zzb;
    }
}
