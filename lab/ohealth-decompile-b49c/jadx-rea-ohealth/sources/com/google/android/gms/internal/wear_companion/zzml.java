package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzml extends zzjjo implements zzjlh {
    private static final zzml zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zzf;
    private int zze = 1;
    private zzjkg zzg = zzjjo.zzaF();

    static {
        zzml zzmlVar = new zzml();
        zzh = zzmlVar;
        zzjjo.zzaw(zzml.class, zzmlVar);
    }

    private zzml() {
    }

    public static zzml zzd(byte[] bArr) throws zzjkj {
        return (zzml) zzjjo.zzaI(zzh, bArr);
    }

    public final zzpe zza() {
        zzpe zzpeVarZzb = zzpe.zzb(this.zze);
        return zzpeVarZzb == null ? zzpe.OK : zzpeVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzmj.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzml();
            case 2:
                return new zzmk(bArr);
            case 3:
                zzpe zzpeVar = zzpe.OK;
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001᠌\u0000\u0002င\u0001\u0003\u001a", new Object[]{"zzb", "zze", zzpd.zza, "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzml.class) {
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

    public final int zzb() {
        return this.zzf;
    }

    public final List zzc() {
        return this.zzg;
    }
}
