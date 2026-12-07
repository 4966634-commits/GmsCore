package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzayi extends zzjjo implements zzjlh {
    private static final zzayi zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private zzaxc zze;
    private zzjml zzg;
    private zzjml zzi;
    private zzjkg zzf = zzjjo.zzaF();
    private zzjhx zzh = zzjhx.zzb;

    static {
        zzayi zzayiVar = new zzayi();
        zzj = zzayiVar;
        zzjjo.zzaw(zzayi.class, zzayiVar);
    }

    private zzayi() {
    }

    public final zzaxc zza() {
        zzaxc zzaxcVar = this.zze;
        return zzaxcVar == null ? zzaxc.zzb() : zzaxcVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzayg.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzayi();
            case 2:
                return new zzayh(bArr);
            case 3:
                return zzjjo.zzax(zzj, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\n\u0005ဉ\u0002", new Object[]{"zzb", "zze", "zzf", zzaxy.class, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzayi.class) {
                    try {
                        zzjjjVar = zzk;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzj);
                            zzk = zzjjjVar;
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

    public final List zzb() {
        return this.zzf;
    }

    public final zzjml zzc() {
        zzjml zzjmlVar = this.zzg;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    public final zzjhx zzd() {
        return this.zzh;
    }

    public final boolean zze() {
        return (this.zzb & 4) != 0;
    }

    public final zzjml zzg() {
        zzjml zzjmlVar = this.zzi;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }
}
