package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzpt extends zzjjo implements zzjlh {
    private static final zzpt zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzjkg zze = zzjjo.zzaF();
    private int zzf;

    static {
        zzpt zzptVar = new zzpt();
        zzg = zzptVar;
        zzjjo.zzaw(zzpt.class, zzptVar);
    }

    private zzpt() {
    }

    public static zzpt zzb(byte[] bArr) throws zzjkj {
        return (zzpt) zzjjo.zzaI(zzg, bArr);
    }

    public final List zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzpr.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzpt();
            case 2:
                return new zzps(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဌ\u0000", new Object[]{"zzb", "zze", zzqd.class, "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzpt.class) {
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
}
