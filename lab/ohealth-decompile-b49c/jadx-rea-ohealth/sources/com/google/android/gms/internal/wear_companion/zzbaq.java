package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzbaq extends zzjjo implements zzjlh {
    private static final zzbaq zze;
    private static volatile zzjlo zzf;
    private zzjla zzb = zzjla.zza();

    static {
        zzbaq zzbaqVar = new zzbaq();
        zze = zzbaqVar;
        zzjjo.zzaw(zzbaq.class, zzbaqVar);
    }

    private zzbaq() {
    }

    public static zzbao zzb() {
        return (zzbao) zze.zzar();
    }

    public static zzbaq zzc() {
        return zze;
    }

    public final Map zza() {
        return Collections.unmodifiableMap(this.zzb);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzban.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbaq();
            case 2:
                return new zzbao(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0001\u0000\u0000\u00022", new Object[]{"zzb", zzbap.zza});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbaq.class) {
                    try {
                        zzjjjVar = zzf;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zze);
                            zzf = zzjjjVar;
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

    public final /* synthetic */ Map zzd() {
        if (!this.zzb.zze()) {
            this.zzb = this.zzb.zzc();
        }
        return this.zzb;
    }
}
