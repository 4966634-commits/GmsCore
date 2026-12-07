package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjj;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzjkj;
import com.google.android.gms.internal.wear_companion.zzjlh;
import com.google.android.gms.internal.wear_companion.zzjlo;

/* loaded from: classes5.dex */
public final class zzba extends zzjjo implements zzjlh {
    private static final zzba zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzba zzbaVar = new zzba();
        zzf = zzbaVar;
        zzjjo.zzaw(zzba.class, zzbaVar);
    }

    private zzba() {
    }

    public static zzba zzb(byte[] bArr) throws zzjkj {
        return (zzba) zzjjo.zzaI(zzf, bArr);
    }

    public final zzaz zza() {
        zzaz zzazVarZzb = zzaz.zzb(this.zze);
        return zzazVarZzb == null ? zzaz.UNKNOWN : zzazVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzav.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzba();
            case 2:
                return new zzaw(bArr);
            case 3:
                zzaz zzazVar = zzaz.UNKNOWN;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzay.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzba.class) {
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
