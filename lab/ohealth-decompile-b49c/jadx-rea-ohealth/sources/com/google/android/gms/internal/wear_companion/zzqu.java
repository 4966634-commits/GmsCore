package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzqu extends zzjjo implements zzjlh {
    private static final zzqu zzf;
    private static volatile zzjlo zzg;
    private zzjkg zzb = zzjjo.zzaF();
    private zzjkg zze = zzjjo.zzaF();

    static {
        zzqu zzquVar = new zzqu();
        zzf = zzquVar;
        zzjjo.zzaw(zzqu.class, zzquVar);
    }

    private zzqu() {
    }

    public static zzqu zzc(byte[] bArr) throws zzjkj {
        return (zzqu) zzjjo.zzaI(zzf, bArr);
    }

    public final List zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzqs.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzqu();
            case 2:
                return new zzqt(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zzb", zzqr.class, "zze", zzql.class});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzqu.class) {
                    try {
                        zzjjjVar = zzg;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzf);
                            zzg = zzjjjVar;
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
        return this.zze;
    }
}
