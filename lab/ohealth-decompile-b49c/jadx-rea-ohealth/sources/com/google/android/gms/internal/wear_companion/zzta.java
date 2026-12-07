package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzta extends zzjjo implements zzjlh {
    private static final zzta zze;
    private static volatile zzjlo zzf;
    private zzjjw zzb = zzjjo.zzaE();

    static {
        zzta zztaVar = new zzta();
        zze = zztaVar;
        zzjjo.zzaw(zzta.class, zztaVar);
    }

    private zzta() {
    }

    public static zzsz zzb() {
        return (zzsz) zze.zzar();
    }

    public static zzta zzc() {
        return zze;
    }

    public final List zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzsy.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzta();
            case 2:
                return new zzsz(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0019", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzta.class) {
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
        zzjjw zzjjwVar = this.zzb;
        if (!zzjjwVar.zza()) {
            int size = zzjjwVar.size();
            this.zzb = zzjjwVar.zzh(size + size);
        }
        zzjhb.zzak(iterable, this.zzb);
    }
}
