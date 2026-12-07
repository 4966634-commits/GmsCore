package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzayo extends zzjjo implements zzjlh {
    private static final zzayo zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private zzaxc zze;

    static {
        zzayo zzayoVar = new zzayo();
        zzf = zzayoVar;
        zzjjo.zzaw(zzayo.class, zzayoVar);
    }

    private zzayo() {
    }

    public final zzaxc zza() {
        zzaxc zzaxcVar = this.zze;
        return zzaxcVar == null ? zzaxc.zzb() : zzaxcVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaym.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzayo();
            case 2:
                return new zzayn(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzayo.class) {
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
