package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzaxo extends zzjjo implements zzjlh {
    private static final zzaxo zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private zzaxc zze;
    private zzjkc zzf = zzjjo.zzaz();
    private zzjml zzg;
    private zzjml zzh;

    static {
        zzaxo zzaxoVar = new zzaxo();
        zzi = zzaxoVar;
        zzjjo.zzaw(zzaxo.class, zzaxoVar);
    }

    private zzaxo() {
    }

    public static zzaxo zzg() {
        return zzi;
    }

    public final zzaxc zza() {
        zzaxc zzaxcVar = this.zze;
        return zzaxcVar == null ? zzaxc.zzb() : zzaxcVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaxm.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaxo();
            case 2:
                return new zzaxn(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002'\u0003ဉ\u0001\u0004ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaxo.class) {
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

    public final List zzb() {
        return this.zzf;
    }

    public final zzjml zzc() {
        zzjml zzjmlVar = this.zzg;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    public final boolean zzd() {
        return (this.zzb & 4) != 0;
    }

    public final zzjml zze() {
        zzjml zzjmlVar = this.zzh;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }
}
