package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzzj extends zzjjo implements zzjlh {
    private static final zzzj zze;
    private static volatile zzjlo zzf;
    private zzjkg zzb = zzjjo.zzaF();

    static {
        zzzj zzzjVar = new zzzj();
        zze = zzzjVar;
        zzjjo.zzaw(zzzj.class, zzzjVar);
    }

    private zzzj() {
    }

    public static zzzi zzb() {
        return (zzzi) zze.zzar();
    }

    public static zzzj zzc() {
        return zze;
    }

    public final List zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzzh.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzzj();
            case 2:
                return new zzzi(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzzj.class) {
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
        zzjkg zzjkgVar = this.zzb;
        if (!zzjkgVar.zza()) {
            this.zzb = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzb);
    }
}
