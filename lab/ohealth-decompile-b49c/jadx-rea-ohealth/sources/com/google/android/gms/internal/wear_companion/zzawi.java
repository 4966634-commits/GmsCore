package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzawi extends zzjjo implements zzjlh {
    private static final zzawi zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzjjr zze;
    private int zzf;

    static {
        zzawi zzawiVar = new zzawi();
        zzg = zzawiVar;
        zzjjo.zzaw(zzawi.class, zzawiVar);
    }

    private zzawi() {
    }

    public static zzawi zza(byte[] bArr) throws zzjkj {
        return (zzawi) zzjjo.zzaI(zzg, bArr);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzawg.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzawi();
            case 2:
                return new zzawh(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzawi.class) {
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

    public final int zzc() {
        int i = this.zzf;
        int i2 = zzawk.zza;
        int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? 0 : zzawk.zzd : zzawk.zzc : zzawk.zzb : zzawk.zza;
        return i3 == 0 ? zzawk.zze : i3;
    }
}
