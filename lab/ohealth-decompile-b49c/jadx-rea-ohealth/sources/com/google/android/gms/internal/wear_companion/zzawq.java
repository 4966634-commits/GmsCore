package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzawq extends zzjjo implements zzjlh {
    private static final zzawq zzk;
    private static volatile zzjlo zzl;
    private int zzb;
    private zzjjr zze;
    private zzjml zzf;
    private zzbaq zzg;
    private zzjkg zzh = zzjjo.zzaF();
    private zzjml zzi;
    private zzjml zzj;

    static {
        zzawq zzawqVar = new zzawq();
        zzk = zzawqVar;
        zzjjo.zzaw(zzawq.class, zzawqVar);
    }

    private zzawq() {
    }

    public static zzawq zzj(byte[] bArr) throws zzjkj {
        return (zzawq) zzjjo.zzaI(zzk, bArr);
    }

    public final zzjjr zza() {
        zzjjr zzjjrVar = this.zze;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzawo.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzawq();
            case 2:
                return new zzawp(bArr);
            case 3:
                return zzjjo.zzax(zzk, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004\u001b\u0005ဉ\u0003\u0006ဉ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", zzhu.class, "zzi", "zzj"});
            case 4:
                return zzk;
            case 5:
                zzjlo zzjloVar = zzl;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzawq.class) {
                    try {
                        zzjjjVar = zzl;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzk);
                            zzl = zzjjjVar;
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

    @Deprecated
    public final boolean zzc() {
        return (this.zzb & 4) != 0;
    }

    @Deprecated
    public final zzbaq zzd() {
        zzbaq zzbaqVar = this.zzg;
        return zzbaqVar == null ? zzbaq.zzc() : zzbaqVar;
    }

    @Deprecated
    public final List zze() {
        return this.zzh;
    }

    public final boolean zzg() {
        return (this.zzb & 8) != 0;
    }

    public final zzjml zzh() {
        zzjml zzjmlVar = this.zzi;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    public final zzjml zzi() {
        zzjml zzjmlVar = this.zzj;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }
}
