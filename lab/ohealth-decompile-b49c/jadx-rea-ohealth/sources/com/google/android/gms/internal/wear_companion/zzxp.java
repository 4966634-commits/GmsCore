package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzxp extends zzjjo implements zzjlh {
    private static final zzxp zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private zzjiq zze;

    static {
        zzxp zzxpVar = new zzxp();
        zzf = zzxpVar;
        zzjjo.zzaw(zzxp.class, zzxpVar);
    }

    private zzxp() {
    }

    public static zzxp zzb() {
        return zzf;
    }

    public final zzjiq zza() {
        zzjiq zzjiqVar = this.zze;
        return zzjiqVar == null ? zzjiq.zzg() : zzjiqVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzxn.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzxp();
            case 2:
                return new zzxo(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzxp.class) {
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
