package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzayf extends zzjjo implements zzjlh {
    private static final zzayf zze;
    private static volatile zzjlo zzf;
    private zzjla zzb = zzjla.zza();

    static {
        zzayf zzayfVar = new zzayf();
        zze = zzayfVar;
        zzjjo.zzaw(zzayf.class, zzayfVar);
    }

    private zzayf() {
    }

    public static zzayf zzb() {
        return zze;
    }

    public final Map zza() {
        return Collections.unmodifiableMap(this.zzb);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzayc.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzayf();
            case 2:
                return new zzayd(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzb", zzaye.zza});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzayf.class) {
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
}
