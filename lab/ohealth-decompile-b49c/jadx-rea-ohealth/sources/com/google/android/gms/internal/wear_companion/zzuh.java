package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzuh extends zzjjo implements zzjlh {
    private static final zzuh zze;
    private static volatile zzjlo zzf;
    private zzjkb zzb = zzjjo.zzaC();

    static {
        zzuh zzuhVar = new zzuh();
        zze = zzuhVar;
        zzjjo.zzaw(zzuh.class, zzuhVar);
    }

    private zzuh() {
    }

    public static zzug zzb() {
        return (zzug) zze.zzar();
    }

    public static zzuh zzc() {
        return zze;
    }

    public final List zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzuf.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzuh();
            case 2:
                return new zzug(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0013", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzuh.class) {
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
        zzjkb zzjkbVar = this.zzb;
        if (!zzjkbVar.zza()) {
            int size = zzjkbVar.size();
            this.zzb = zzjkbVar.zzh(size + size);
        }
        zzjhb.zzak(iterable, this.zzb);
    }
}
