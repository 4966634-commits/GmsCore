package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzue extends zzjjo implements zzjlh {
    private static final zzue zze;
    private static volatile zzjlo zzf;
    private zzjjx zzb = zzjjo.zzaD();

    static {
        zzue zzueVar = new zzue();
        zze = zzueVar;
        zzjjo.zzaw(zzue.class, zzueVar);
    }

    private zzue() {
    }

    public static zzud zzb() {
        return (zzud) zze.zzar();
    }

    public static zzue zzc() {
        return zze;
    }

    public final List zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzuc.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzue();
            case 2:
                return new zzud(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0012", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzue.class) {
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

    public final /* synthetic */ void zzd(Iterable iterable) {
        zzjjx zzjjxVar = this.zzb;
        if (!zzjjxVar.zza()) {
            int size = zzjjxVar.size();
            this.zzb = zzjjxVar.zzh(size + size);
        }
        zzjhb.zzak(iterable, this.zzb);
    }
}
