package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzcii extends zzjjo implements zzjlh {
    private static final zzcii zze;
    private static volatile zzjlo zzf;
    private zzjla zzb = zzjla.zza();

    static {
        zzcii zzciiVar = new zzcii();
        zze = zzciiVar;
        zzjjo.zzaw(zzcii.class, zzciiVar);
    }

    private zzcii() {
    }

    public static zzcig zzc() {
        return (zzcig) zze.zzar();
    }

    public final Map zza() {
        return Collections.unmodifiableMap(this.zzb);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzcif.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzcii();
            case 2:
                return new zzcig(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzb", zzcih.zza});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzcii.class) {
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
    public final zzcic zzb(String str, zzcic zzcicVar) {
        str.getClass();
        zzcic zzcicVar2 = (zzcic) this.zzb.get(str);
        return zzcicVar2 != null ? zzcicVar2 : zzcicVar;
    }

    public final /* synthetic */ Map zzd() {
        if (!this.zzb.zze()) {
            this.zzb = this.zzb.zzc();
        }
        return this.zzb;
    }
}
