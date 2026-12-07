package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzazz extends zzjjo implements zzjlh {
    private static final zzazz zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private zzjjr zze;
    private zzjjr zzf;
    private zzjjr zzg;
    private zzjjr zzh;

    static {
        zzazz zzazzVar = new zzazz();
        zzi = zzazzVar;
        zzjjo.zzaw(zzazz.class, zzazzVar);
    }

    private zzazz() {
    }

    public static zzazz zze() {
        return zzi;
    }

    public final zzjjr zza() {
        zzjjr zzjjrVar = this.zze;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzazx.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzazz();
            case 2:
                return new zzazy(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzazz.class) {
                    try {
                        zzjjjVar = zzj;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzi);
                            zzj = zzjjjVar;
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

    public final zzjjr zzb() {
        zzjjr zzjjrVar = this.zzf;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }

    public final zzjjr zzc() {
        zzjjr zzjjrVar = this.zzg;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }

    public final zzjjr zzd() {
        zzjjr zzjjrVar = this.zzh;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }
}
