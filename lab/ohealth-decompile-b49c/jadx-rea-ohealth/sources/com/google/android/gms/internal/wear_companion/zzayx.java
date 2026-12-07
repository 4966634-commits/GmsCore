package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzayx extends zzjjo implements zzjlh {
    private static final zzayx zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private zzaxf zze;
    private zzjkg zzf = zzjjo.zzaF();
    private zzjin zzg;
    private zzjin zzh;
    private zzjin zzi;

    static {
        zzayx zzayxVar = new zzayx();
        zzj = zzayxVar;
        zzjjo.zzaw(zzayx.class, zzayxVar);
    }

    private zzayx() {
    }

    public static zzayx zzg() {
        return zzj;
    }

    public final zzaxf zza() {
        zzaxf zzaxfVar = this.zze;
        return zzaxfVar == null ? zzaxf.zzg() : zzaxfVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzayv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzayx();
            case 2:
                return new zzayw(bArr);
            case 3:
                return zzjjo.zzax(zzj, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဉ\u0001\u0004ဉ\u0002\u0005ဉ\u0003", new Object[]{"zzb", "zze", "zzf", zzayu.class, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzayx.class) {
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

    public final zzjin zzc() {
        zzjin zzjinVar = this.zzg;
        return zzjinVar == null ? zzjin.zzd() : zzjinVar;
    }

    public final zzjin zzd() {
        zzjin zzjinVar = this.zzh;
        return zzjinVar == null ? zzjin.zzd() : zzjinVar;
    }

    public final zzjin zze() {
        zzjin zzjinVar = this.zzi;
        return zzjinVar == null ? zzjin.zzd() : zzjinVar;
    }
}
