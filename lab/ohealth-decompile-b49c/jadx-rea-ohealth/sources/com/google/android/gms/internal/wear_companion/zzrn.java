package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzrn extends zzjjo implements zzjlh {
    private static final zzrn zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private boolean zze;

    static {
        zzrn zzrnVar = new zzrn();
        zzf = zzrnVar;
        zzjjo.zzaw(zzrn.class, zzrnVar);
    }

    private zzrn() {
    }

    public static zzrn zzb(byte[] bArr) throws zzjkj {
        return (zzrn) zzjjo.zzaI(zzf, bArr);
    }

    public final boolean zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzrl.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzrn();
            case 2:
                return new zzrm(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzrn.class) {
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
