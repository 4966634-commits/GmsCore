package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzaub extends zzjjo implements zzjlh {
    private static final zzaub zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzbaq zze;
    private zzjkg zzf = zzjjo.zzaF();

    static {
        zzaub zzaubVar = new zzaub();
        zzg = zzaubVar;
        zzjjo.zzaw(zzaub.class, zzaubVar);
    }

    private zzaub() {
    }

    public static zzaub zzc() {
        return zzg;
    }

    public final zzbaq zza() {
        zzbaq zzbaqVar = this.zze;
        return zzbaqVar == null ? zzbaq.zzc() : zzbaqVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzatz.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaub();
            case 2:
                return new zzaua(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"zzb", "zze", "zzf", zzhu.class});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaub.class) {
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
