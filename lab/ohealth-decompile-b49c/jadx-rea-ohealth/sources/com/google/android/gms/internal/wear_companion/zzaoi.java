package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzaoi extends zzjjo implements zzjlh {
    private static final zzaoi zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzjkg zze = zzjjo.zzaF();
    private int zzf = 5;

    static {
        zzaoi zzaoiVar = new zzaoi();
        zzg = zzaoiVar;
        zzjjo.zzaw(zzaoi.class, zzaoiVar);
    }

    private zzaoi() {
    }

    public static zzaoi zzc(byte[] bArr) throws zzjkj {
        return (zzaoi) zzjjo.zzaI(zzg, bArr);
    }

    public final List zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaog.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaoi();
            case 2:
                return new zzaoh(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002င\u0000", new Object[]{"zzb", "zze", zzaoc.class, "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaoi.class) {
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

    public final int zzb() {
        return this.zzf;
    }
}
