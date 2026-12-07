package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzuv extends zzjjo implements zzjlh {
    private static final zzuv zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzzz zze;
    private zzzz zzf;
    private zzzz zzg;

    static {
        zzuv zzuvVar = new zzuv();
        zzh = zzuvVar;
        zzjjo.zzaw(zzuv.class, zzuvVar);
    }

    private zzuv() {
    }

    public static zzuv zzh() {
        return zzh;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzut.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzuv();
            case 2:
                return new zzuu(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzuv.class) {
                    try {
                        zzjjjVar = zzi;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzh);
                            zzi = zzjjjVar;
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

    public final zzzz zzb() {
        zzzz zzzzVar = this.zze;
        return zzzzVar == null ? zzzz.zzh() : zzzzVar;
    }

    public final boolean zzc() {
        return (this.zzb & 2) != 0;
    }

    public final zzzz zzd() {
        zzzz zzzzVar = this.zzf;
        return zzzzVar == null ? zzzz.zzh() : zzzzVar;
    }

    public final boolean zze() {
        return (this.zzb & 4) != 0;
    }

    public final zzzz zzg() {
        zzzz zzzzVar = this.zzg;
        return zzzzVar == null ? zzzz.zzh() : zzzzVar;
    }
}
