package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjj;
import com.google.android.gms.internal.wear_companion.zzjjo;
import com.google.android.gms.internal.wear_companion.zzjkc;
import com.google.android.gms.internal.wear_companion.zzjkd;
import com.google.android.gms.internal.wear_companion.zzjke;
import com.google.android.gms.internal.wear_companion.zzjkj;
import com.google.android.gms.internal.wear_companion.zzjlh;
import com.google.android.gms.internal.wear_companion.zzjlo;
import java.util.List;

/* loaded from: classes5.dex */
public final class zzcj extends zzjjo implements zzjlh {
    private static final zzjkd zze = new zzcg();
    private static final zzcj zzf;
    private static volatile zzjlo zzg;
    private zzjkc zzb = zzjjo.zzaz();

    static {
        zzcj zzcjVar = new zzcj();
        zzf = zzcjVar;
        zzjjo.zzaw(zzcj.class, zzcjVar);
    }

    private zzcj() {
    }

    public static zzcj zzb(byte[] bArr) throws zzjkj {
        return (zzcj) zzjjo.zzaI(zzf, bArr);
    }

    public final List zza() {
        return new zzjke(this.zzb, zze);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzch.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzcj();
            case 2:
                return new zzci(bArr);
            case 3:
                zzaa zzaaVar = zzaa.UNKNOWN;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001ࠬ", new Object[]{"zzb", zzz.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzcj.class) {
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
