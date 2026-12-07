package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzic extends zzjjo implements zzjlh {
    private static final zzic zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private zzjml zze;
    private zzjml zzf;
    private zzjml zzg;
    private zzjkg zzh = zzjjo.zzaF();

    static {
        zzic zzicVar = new zzic();
        zzi = zzicVar;
        zzjjo.zzaw(zzic.class, zzicVar);
    }

    private zzic() {
    }

    public static zzic zze(byte[] bArr) throws zzjkj {
        return (zzic) zzjjo.zzaI(zzi, bArr);
    }

    public final zzjml zza() {
        zzjml zzjmlVar = this.zze;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzia.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzic();
            case 2:
                return new zzib(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", zzif.class});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzic.class) {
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

    public final zzjml zzb() {
        zzjml zzjmlVar = this.zzf;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    public final zzjml zzc() {
        zzjml zzjmlVar = this.zzg;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    public final List zzd() {
        return this.zzh;
    }
}
