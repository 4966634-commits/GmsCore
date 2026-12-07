package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjj;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzjlh;
import com.google.android.gms.internal.wear_companion.zzjlo;

/* loaded from: classes5.dex */
public final class zzbm extends zzjjo implements zzjlh {
    private static final zzbm zzb;
    private static volatile zzjlo zze;

    static {
        zzbm zzbmVar = new zzbm();
        zzb = zzbmVar;
        zzjjo.zzaw(zzbm.class, zzbmVar);
    }

    private zzbm() {
    }

    public static zzbm zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbk.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbm();
            case 2:
                return new zzbl(bArr);
            case 3:
                return zzjjo.zzax(zzb, "\u0001\u0000", null);
            case 4:
                return zzb;
            case 5:
                zzjlo zzjloVar = zze;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbm.class) {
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
