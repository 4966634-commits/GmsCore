package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzchn extends zzjjo implements zzjlh {
    private static final zzchn zze;
    private static volatile zzjlo zzf;
    private zzjla zzb = zzjla.zza();

    static {
        zzchn zzchnVar = new zzchn();
        zze = zzchnVar;
        zzjjo.zzaw(zzchn.class, zzchnVar);
    }

    private zzchn() {
    }

    public static zzchl zzc() {
        return (zzchl) zze.zzar();
    }

    public final Map zza() {
        return Collections.unmodifiableMap(this.zzb);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzchk.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzchn();
            case 2:
                return new zzchl(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzb", zzchm.zza});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzchn.class) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public final zzchj zzb(String str, zzchj zzchjVar) {
        str.getClass();
        zzchj zzchjVar2 = (zzchj) this.zzb.get(str);
        if (zzchjVar2 != null) {
            return zzchjVar2;
        }
        return null;
    }

    public final /* synthetic */ Map zzd() {
        if (!this.zzb.zze()) {
            this.zzb = this.zzb.zzc();
        }
        return this.zzb;
    }
}
