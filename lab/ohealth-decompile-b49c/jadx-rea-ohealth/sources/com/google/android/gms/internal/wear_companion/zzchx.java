package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzchx extends zzjjo implements zzjlh {
    private static final zzchx zze;
    private static volatile zzjlo zzf;
    private zzjla zzb = zzjla.zza();

    static {
        zzchx zzchxVar = new zzchx();
        zze = zzchxVar;
        zzjjo.zzaw(zzchx.class, zzchxVar);
    }

    private zzchx() {
    }

    public static zzchv zzb() {
        return (zzchv) zze.zzar();
    }

    public final Map zza() {
        return Collections.unmodifiableMap(this.zzb);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzchu.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzchx();
            case 2:
                return new zzchv(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzb", zzchw.zza});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzchx.class) {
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

    public final /* synthetic */ Map zzc() {
        if (!this.zzb.zze()) {
            this.zzb = this.zzb.zzc();
        }
        return this.zzb;
    }
}
