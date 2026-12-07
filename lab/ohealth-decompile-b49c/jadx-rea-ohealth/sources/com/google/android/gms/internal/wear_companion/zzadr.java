package com.google.android.gms.internal.wear_companion;

import java.util.Map;

/* loaded from: classes3.dex */
public final class zzadr extends zzjjo implements zzjlh {
    private static final zzadr zze;
    private static volatile zzjlo zzf;
    private zzjla zzb = zzjla.zza();

    static {
        zzadr zzadrVar = new zzadr();
        zze = zzadrVar;
        zzjjo.zzaw(zzadr.class, zzadrVar);
    }

    private zzadr() {
    }

    public static zzadp zza() {
        return (zzadp) zze.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzado.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzadr();
            case 2:
                return new zzadp(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzb", zzadq.zza});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzadr.class) {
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

    public final /* synthetic */ Map zzb() {
        if (!this.zzb.zze()) {
            this.zzb = this.zzb.zzc();
        }
        return this.zzb;
    }
}
