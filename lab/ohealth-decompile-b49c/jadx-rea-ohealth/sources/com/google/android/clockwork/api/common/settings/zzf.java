package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjj;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzjlh;
import com.google.android.gms.internal.wear_companion.zzjlo;

/* loaded from: classes5.dex */
public final class zzf extends zzjjo implements zzjlh {
    private static final zzf zzb;
    private static volatile zzjlo zze;

    static {
        zzf zzfVar = new zzf();
        zzb = zzfVar;
        zzjjo.zzaw(zzf.class, zzfVar);
    }

    private zzf() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzd.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzf();
            case 2:
                return new zze(bArr);
            case 3:
                return zzjjo.zzax(zzb, "\u0001\u0000", null);
            case 4:
                return zzb;
            case 5:
                zzjlo zzjloVar = zze;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzf.class) {
                    try {
                        zzjjjVar = zze;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzb);
                            zze = zzjjjVar;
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
