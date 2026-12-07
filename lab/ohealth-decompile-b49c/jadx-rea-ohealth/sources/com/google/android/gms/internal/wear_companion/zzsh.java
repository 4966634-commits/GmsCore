package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzsh extends zzjjo implements zzjlh {
    private static final zzsh zze;
    private static volatile zzjlo zzf;
    private zzjkg zzb = zzjjo.zzaF();

    static {
        zzsh zzshVar = new zzsh();
        zze = zzshVar;
        zzjjo.zzaw(zzsh.class, zzshVar);
    }

    private zzsh() {
    }

    public static zzsg zzb() {
        return (zzsg) zze.zzar();
    }

    public final List zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzsf.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzsh();
            case 2:
                return new zzsg(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", zzse.class});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzsh.class) {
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

    public final /* synthetic */ void zzc(Iterable iterable) {
        zzjkg zzjkgVar = this.zzb;
        if (!zzjkgVar.zza()) {
            this.zzb = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzb);
    }
}
