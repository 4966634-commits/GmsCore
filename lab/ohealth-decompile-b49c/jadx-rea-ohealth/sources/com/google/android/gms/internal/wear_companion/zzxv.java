package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzxv extends zzjjo implements zzjlh {
    private static final zzxv zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzxv zzxvVar = new zzxv();
        zzf = zzxvVar;
        zzjjo.zzaw(zzxv.class, zzxvVar);
    }

    private zzxv() {
    }

    public static zzxv zzb() {
        return zzf;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzxt.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzxv();
            case 2:
                return new zzxu(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzxv.class) {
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
