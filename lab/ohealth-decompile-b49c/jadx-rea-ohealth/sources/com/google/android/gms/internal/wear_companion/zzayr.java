package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzayr extends zzjjo implements zzjlh {
    private static final zzayr zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzaxf zze;
    private zzjkg zzf = zzjjo.zzaF();

    static {
        zzayr zzayrVar = new zzayr();
        zzg = zzayrVar;
        zzjjo.zzaw(zzayr.class, zzayrVar);
    }

    private zzayr() {
    }

    public static zzayr zzc() {
        return zzg;
    }

    public final zzaxf zza() {
        zzaxf zzaxfVar = this.zze;
        return zzaxfVar == null ? zzaxf.zzg() : zzaxfVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzayp.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzayr();
            case 2:
                return new zzayq(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"zzb", "zze", "zzf", zzayo.class});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzayr.class) {
                    try {
                        zzjjjVar = zzh;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzg);
                            zzh = zzjjjVar;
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
}
