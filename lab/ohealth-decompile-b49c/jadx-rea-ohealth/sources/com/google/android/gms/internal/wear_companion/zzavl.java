package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzavl extends zzjjo implements zzjlh {
    private static final zzavl zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private zzjkg zze = zzjjo.zzaF();

    static {
        zzavl zzavlVar = new zzavl();
        zzf = zzavlVar;
        zzjjo.zzaw(zzavl.class, zzavlVar);
    }

    private zzavl() {
    }

    public static zzavl zzb() {
        return zzf;
    }

    public final List zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzavh.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzavl();
            case 2:
                return new zzavi(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002Ț", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzavl.class) {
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
        int i2 = zzavk.zza;
        int i3 = i != 0 ? i != 1 ? i != 2 ? 0 : zzavk.zzc : zzavk.zzb : zzavk.zza;
        return i3 == 0 ? zzavk.zzd : i3;
    }
}
