package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjj;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzjkj;
import com.google.android.gms.internal.wear_companion.zzjlh;
import com.google.android.gms.internal.wear_companion.zzjlo;

/* loaded from: classes5.dex */
public final class zzo extends zzjjo implements zzjlh {
    private static final zzo zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzo zzoVar = new zzo();
        zzf = zzoVar;
        zzjjo.zzaw(zzo.class, zzoVar);
    }

    private zzo() {
    }

    public static zzo zzb(byte[] bArr) throws zzjkj {
        return (zzo) zzjjo.zzaI(zzf, bArr);
    }

    public final zzn zza() {
        zzn zznVarZzb = zzn.zzb(this.zze);
        return zznVarZzb == null ? zzn.UNKNOWN : zznVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzj.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzo();
            case 2:
                return new zzk(bArr);
            case 3:
                zzn zznVar = zzn.UNKNOWN;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzm.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzo.class) {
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
