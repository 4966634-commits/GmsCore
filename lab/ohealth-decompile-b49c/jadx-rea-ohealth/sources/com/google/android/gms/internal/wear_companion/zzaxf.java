package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaxf extends zzjjo implements zzjlh {
    private static final zzaxf zzk;
    private static volatile zzjlo zzl;
    private int zzb;
    private zzjml zze;
    private zzjml zzf;
    private zzjml zzg;
    private zzjjr zzi;
    private zzjhx zzh = zzjhx.zzb;
    private zzjkc zzj = zzjjo.zzaz();

    static {
        zzaxf zzaxfVar = new zzaxf();
        zzk = zzaxfVar;
        zzjjo.zzaw(zzaxf.class, zzaxfVar);
    }

    private zzaxf() {
    }

    public static zzaxf zzg() {
        return zzk;
    }

    public final zzjml zza() {
        zzjml zzjmlVar = this.zze;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaxd.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaxf();
            case 2:
                return new zzaxe(bArr);
            case 3:
                return zzjjo.zzax(zzk, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004\n\u0005ဉ\u0003\u0006'", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzk;
            case 5:
                zzjlo zzjloVar = zzl;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaxf.class) {
                    try {
                        zzjjjVar = zzl;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzk);
                            zzl = zzjjjVar;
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

    public final zzjml zzb() {
        zzjml zzjmlVar = this.zzf;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    public final zzjml zzc() {
        zzjml zzjmlVar = this.zzg;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    public final zzjhx zzd() {
        return this.zzh;
    }

    public final zzjjr zze() {
        zzjjr zzjjrVar = this.zzi;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }
}
