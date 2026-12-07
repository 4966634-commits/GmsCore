package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzavf extends zzjjo implements zzjlh {
    private static final zzavf zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private zzjkg zze = zzjjo.zzaF();

    static {
        zzavf zzavfVar = new zzavf();
        zzf = zzavfVar;
        zzjjo.zzaw(zzavf.class, zzavfVar);
    }

    private zzavf() {
    }

    public static zzavf zzb(byte[] bArr) throws zzjkj {
        return (zzavf) zzjjo.zzaI(zzf, bArr);
    }

    public final List zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzavb.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzavf();
            case 2:
                return new zzavc(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"zzb", "zze", zzauj.class});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzavf.class) {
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

    public final int zzd() {
        int i = this.zzb;
        int i2 = zzave.zza;
        int i3 = i != 0 ? i != 1 ? i != 2 ? 0 : zzave.zzc : zzave.zzb : zzave.zza;
        return i3 == 0 ? zzave.zzd : i3;
    }
}
