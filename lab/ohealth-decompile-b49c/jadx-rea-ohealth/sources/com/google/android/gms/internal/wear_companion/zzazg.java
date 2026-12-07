package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzazg extends zzjjo implements zzjlh {
    private static final zzazg zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzaxf zze;
    private zzjkg zzf = zzjjo.zzaF();
    private zzazd zzg;

    static {
        zzazg zzazgVar = new zzazg();
        zzh = zzazgVar;
        zzjjo.zzaw(zzazg.class, zzazgVar);
    }

    private zzazg() {
    }

    public static zzazg zzd() {
        return zzh;
    }

    public final zzaxf zza() {
        zzaxf zzaxfVar = this.zze;
        return zzaxfVar == null ? zzaxf.zzg() : zzaxfVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaze.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzazg();
            case 2:
                return new zzazf(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဉ\u0001", new Object[]{"zzb", "zze", "zzf", zzazd.class, "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzazg.class) {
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

    public final List zzb() {
        return this.zzf;
    }

    public final zzazd zzc() {
        zzazd zzazdVar = this.zzg;
        return zzazdVar == null ? zzazd.zzh() : zzazdVar;
    }
}
