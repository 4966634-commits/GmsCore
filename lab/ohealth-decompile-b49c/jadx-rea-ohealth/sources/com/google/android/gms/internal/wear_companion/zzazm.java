package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzazm extends zzjjo implements zzjlh {
    private static final zzazm zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private zzaxf zze;
    private zzjkg zzf = zzjjo.zzaF();
    private zzjju zzg;
    private zzjju zzh;
    private zzjju zzi;

    static {
        zzazm zzazmVar = new zzazm();
        zzj = zzazmVar;
        zzjjo.zzaw(zzazm.class, zzazmVar);
    }

    private zzazm() {
    }

    public static zzazm zzg() {
        return zzj;
    }

    public final zzaxf zza() {
        zzaxf zzaxfVar = this.zze;
        return zzaxfVar == null ? zzaxf.zzg() : zzaxfVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzazk.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzazm();
            case 2:
                return new zzazl(bArr);
            case 3:
                return zzjjo.zzax(zzj, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဉ\u0001\u0004ဉ\u0002\u0005ဉ\u0003", new Object[]{"zzb", "zze", "zzf", zzazj.class, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzazm.class) {
                    try {
                        zzjjjVar = zzk;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzj);
                            zzk = zzjjjVar;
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

    public final zzjju zzc() {
        zzjju zzjjuVar = this.zzg;
        return zzjjuVar == null ? zzjju.zzd() : zzjjuVar;
    }

    public final zzjju zzd() {
        zzjju zzjjuVar = this.zzh;
        return zzjjuVar == null ? zzjju.zzd() : zzjjuVar;
    }

    public final zzjju zze() {
        zzjju zzjjuVar = this.zzi;
        return zzjjuVar == null ? zzjju.zzd() : zzjjuVar;
    }
}
