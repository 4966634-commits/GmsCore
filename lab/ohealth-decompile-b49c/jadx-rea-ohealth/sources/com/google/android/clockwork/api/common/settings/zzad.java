package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjj;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzjkj;
import com.google.android.gms.internal.wear_companion.zzjlh;
import com.google.android.gms.internal.wear_companion.zzjlo;

/* loaded from: classes5.dex */
public final class zzad extends zzjjo<zzad, zzac> implements zzjlh {
    private static final zzad zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzad zzadVar = new zzad();
        zzf = zzadVar;
        zzjjo.zzaw(zzad.class, zzadVar);
    }

    private zzad() {
    }

    public static zzad zzb(byte[] bArr) throws zzjkj {
        return (zzad) zzjjo.zzaI(zzf, bArr);
    }

    public final zzaa zza() {
        zzaa zzaaVarZzb = zzaa.zzb(this.zze);
        return zzaaVarZzb == null ? zzaa.UNKNOWN : zzaaVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzab.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzad();
            case 2:
                return new zzac(bArr);
            case 3:
                zzaa zzaaVar = zzaa.UNKNOWN;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzz.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzad.class) {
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
}
