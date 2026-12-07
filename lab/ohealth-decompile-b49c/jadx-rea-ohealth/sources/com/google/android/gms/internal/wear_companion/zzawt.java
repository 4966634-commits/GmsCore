package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzawt extends zzjjo implements zzjlh {
    private static final zzawt zze;
    private static volatile zzjlo zzf;
    private zzjkc zzb = zzjjo.zzaz();

    static {
        zzawt zzawtVar = new zzawt();
        zze = zzawtVar;
        zzjjo.zzaw(zzawt.class, zzawtVar);
    }

    private zzawt() {
    }

    public static zzawt zzb(byte[] bArr) throws zzjkj {
        return (zzawt) zzjjo.zzaI(zze, bArr);
    }

    public final List zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzawr.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzawt();
            case 2:
                return new zzaws(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001'", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzawt.class) {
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
