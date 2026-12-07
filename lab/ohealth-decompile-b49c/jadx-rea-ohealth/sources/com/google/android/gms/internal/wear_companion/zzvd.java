package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzvd extends zzjjo implements zzjlh {
    private static final zzvd zze;
    private static volatile zzjlo zzf;
    private zzjkf zzb = zzjjo.zzaB();

    static {
        zzvd zzvdVar = new zzvd();
        zze = zzvdVar;
        zzjjo.zzaw(zzvd.class, zzvdVar);
    }

    private zzvd() {
    }

    public static zzvc zzb() {
        return (zzvc) zze.zzar();
    }

    public static zzvd zzc() {
        return zze;
    }

    public final List zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzvb.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzvd();
            case 2:
                return new zzvc(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0014", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzvd.class) {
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
        zzjkf zzjkfVar = this.zzb;
        if (!zzjkfVar.zza()) {
            int size = zzjkfVar.size();
            this.zzb = zzjkfVar.zzh(size + size);
        }
        zzjhb.zzak(iterable, this.zzb);
    }
}
