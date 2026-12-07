package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzatv extends zzjjo implements zzjlh {
    private static final zzatv zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzjjr zze;
    private int zzf;
    private zzjml zzg;

    static {
        zzatv zzatvVar = new zzatv();
        zzh = zzatvVar;
        zzjjo.zzaw(zzatv.class, zzatvVar);
    }

    private zzatv() {
    }

    public static zzatv zzd(byte[] bArr) throws zzjkj {
        return (zzatv) zzjjo.zzaI(zzh, bArr);
    }

    public final zzjjr zza() {
        zzjjr zzjjrVar = this.zze;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzatt.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzatv();
            case 2:
                return new zzatu(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzatv.class) {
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

    public final zzath zzb() {
        int i = this.zzf;
        zzath zzathVar = zzath.ACTION_NOT_SPECIFIED;
        zzath zzathVar2 = i != 0 ? i != 1 ? i != 2 ? null : zzath.ACTION_OPEN_PHOTO_PICKER : zzath.ACTION_OPEN_EDITOR : zzath.ACTION_NOT_SPECIFIED;
        return zzathVar2 == null ? zzath.UNRECOGNIZED : zzathVar2;
    }

    public final zzjml zzc() {
        zzjml zzjmlVar = this.zzg;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }
}
