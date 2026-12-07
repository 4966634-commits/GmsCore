package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaac extends zzjjo implements zzjlh {
    private static final zzaac zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzvo zze;
    private zzzs zzf;

    static {
        zzaac zzaacVar = new zzaac();
        zzg = zzaacVar;
        zzjjo.zzaw(zzaac.class, zzaacVar);
    }

    private zzaac() {
    }

    public static zzaac zze(byte[] bArr) throws zzjkj {
        return (zzaac) zzjjo.zzaI(zzg, bArr);
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaaa.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaac();
            case 2:
                return new zzaab(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaac.class) {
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

    public final zzvo zzb() {
        zzvo zzvoVar = this.zze;
        return zzvoVar == null ? zzvo.zzd() : zzvoVar;
    }

    public final boolean zzc() {
        return (this.zzb & 2) != 0;
    }

    public final zzzs zzd() {
        zzzs zzzsVar = this.zzf;
        return zzzsVar == null ? zzzs.zze() : zzzsVar;
    }
}
