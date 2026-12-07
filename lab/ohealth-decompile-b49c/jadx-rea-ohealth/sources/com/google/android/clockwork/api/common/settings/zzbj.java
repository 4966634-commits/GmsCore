package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjj;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzjkj;
import com.google.android.gms.internal.wear_companion.zzjlh;
import com.google.android.gms.internal.wear_companion.zzjlo;

/* loaded from: classes5.dex */
public final class zzbj extends zzjjo implements zzjlh {
    private static final zzbj zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzbj zzbjVar = new zzbj();
        zzf = zzbjVar;
        zzjjo.zzaw(zzbj.class, zzbjVar);
    }

    private zzbj() {
    }

    public static zzbj zzb(byte[] bArr) throws zzjkj {
        return (zzbj) zzjjo.zzaI(zzf, bArr);
    }

    public final zzbi zza() {
        zzbi zzbiVarZzb = zzbi.zzb(this.zze);
        return zzbiVarZzb == null ? zzbi.UNKNOWN : zzbiVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbe.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbj();
            case 2:
                return new zzbf(bArr);
            case 3:
                zzbi zzbiVar = zzbi.UNKNOWN;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzbh.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbj.class) {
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
