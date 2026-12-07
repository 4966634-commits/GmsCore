package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaay extends zzjjo implements zzjlh {
    private static final zzaay zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private String zze = "";
    private zzjiq zzf;

    static {
        zzaay zzaayVar = new zzaay();
        zzg = zzaayVar;
        zzjjo.zzaw(zzaay.class, zzaayVar);
    }

    private zzaay() {
    }

    public static zzaay zzd(byte[] bArr) throws zzjkj {
        return (zzaay) zzjjo.zzaI(zzg, bArr);
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaaw.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaay();
            case 2:
                return new zzaax(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaay.class) {
                    try {
                        zzjjjVar = zzh;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzg);
                            zzh = zzjjjVar;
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

    public final boolean zzb() {
        return (this.zzb & 2) != 0;
    }

    public final zzjiq zzc() {
        zzjiq zzjiqVar = this.zzf;
        return zzjiqVar == null ? zzjiq.zzg() : zzjiqVar;
    }
}
