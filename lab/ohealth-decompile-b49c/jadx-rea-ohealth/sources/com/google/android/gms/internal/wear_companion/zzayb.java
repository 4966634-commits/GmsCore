package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzayb extends zzjjo implements zzjlh {
    private static final zzayb zzn;
    private static volatile zzjlo zzo;
    private int zzb;
    private zzazz zze;
    private int zzf;
    private zzjkc zzg = zzjjo.zzaz();
    private zzjjr zzh;
    private zzjhk zzi;
    private zzjjr zzj;
    private zzjhk zzk;
    private zzjhk zzl;
    private zzjml zzm;

    static {
        zzayb zzaybVar = new zzayb();
        zzn = zzaybVar;
        zzjjo.zzaw(zzayb.class, zzaybVar);
    }

    private zzayb() {
    }

    public static zzayb zze() {
        return zzn;
    }

    public final zzazz zza() {
        zzazz zzazzVar = this.zze;
        return zzazzVar == null ? zzazz.zze() : zzazzVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaxz.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzayb();
            case 2:
                return new zzaya(bArr);
            case 3:
                return zzjjo.zzax(zzn, "\u0000\t\u0000\u0001\u0001\n\t\u0000\u0001\u0000\u0001ဉ\u0000\u0002\f\u0003'\u0005ဉ\u0001\u0006ဉ\u0002\u0007ဉ\u0003\bဉ\u0004\tဉ\u0005\nဉ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzn;
            case 5:
                zzjlo zzjloVar = zzo;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzayb.class) {
                    try {
                        zzjjjVar = zzo;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzn);
                            zzo = zzjjjVar;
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
        return this.zzg;
    }

    public final zzjhk zzc() {
        zzjhk zzjhkVar = this.zzk;
        return zzjhkVar == null ? zzjhk.zzd() : zzjhkVar;
    }

    public final zzjhk zzd() {
        zzjhk zzjhkVar = this.zzl;
        return zzjhkVar == null ? zzjhk.zzd() : zzjhkVar;
    }
}
