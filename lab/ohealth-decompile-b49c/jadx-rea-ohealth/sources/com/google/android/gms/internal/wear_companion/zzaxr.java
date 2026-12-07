package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzaxr extends zzjjo implements zzjlh {
    private static final zzaxr zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzaxf zze;
    private zzjkg zzf = zzjjo.zzaF();
    private zzaxo zzg;

    static {
        zzaxr zzaxrVar = new zzaxr();
        zzh = zzaxrVar;
        zzjjo.zzaw(zzaxr.class, zzaxrVar);
    }

    private zzaxr() {
    }

    public static zzaxr zzd() {
        return zzh;
    }

    public final zzaxf zza() {
        zzaxf zzaxfVar = this.zze;
        return zzaxfVar == null ? zzaxf.zzg() : zzaxfVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaxp.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaxr();
            case 2:
                return new zzaxq(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဉ\u0001", new Object[]{"zzb", "zze", "zzf", zzaxo.class, "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaxr.class) {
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

    public final zzaxo zzc() {
        zzaxo zzaxoVar = this.zzg;
        return zzaxoVar == null ? zzaxo.zzg() : zzaxoVar;
    }
}
