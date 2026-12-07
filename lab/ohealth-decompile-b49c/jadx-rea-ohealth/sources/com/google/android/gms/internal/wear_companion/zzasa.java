package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzasa extends zzjjo implements zzjlh {
    private static final zzasa zzk;
    private static volatile zzjlo zzl;
    private int zzb;
    private int zze = 0;
    private Object zzf;
    private zzayf zzg;
    private int zzh;
    private zzbaq zzi;
    private zzasw zzj;

    static {
        zzasa zzasaVar = new zzasa();
        zzk = zzasaVar;
        zzjjo.zzaw(zzasa.class, zzasaVar);
    }

    private zzasa() {
    }

    public static zzasa zzn() {
        return zzk;
    }

    public final boolean zza() {
        return this.zze == 1;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzary.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzasa();
            case 2:
                return new zzarz(bArr);
            case 3:
                return zzjjo.zzax(zzk, "\u0000\u0006\u0001\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001<\u0000\u0002ဉ\u0000\u0003င\u0001\u0004=\u0000\u0005ဉ\u0002\u0006ဉ\u0003", new Object[]{"zzf", "zze", "zzb", zzbaf.class, "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzk;
            case 5:
                zzjlo zzjloVar = zzl;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzasa.class) {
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

    public final zzbaf zzb() {
        return this.zze == 1 ? (zzbaf) this.zzf : zzbaf.zzd();
    }

    public final boolean zzc() {
        return this.zze == 4;
    }

    public final zzjhx zzd() {
        return this.zze == 4 ? (zzjhx) this.zzf : zzjhx.zzb;
    }

    public final boolean zze() {
        return (this.zzb & 1) != 0;
    }

    public final zzayf zzg() {
        zzayf zzayfVar = this.zzg;
        return zzayfVar == null ? zzayf.zzb() : zzayfVar;
    }

    public final boolean zzh() {
        return (this.zzb & 2) != 0;
    }

    public final int zzi() {
        return this.zzh;
    }

    public final boolean zzj() {
        return (this.zzb & 4) != 0;
    }

    public final zzbaq zzk() {
        zzbaq zzbaqVar = this.zzi;
        return zzbaqVar == null ? zzbaq.zzc() : zzbaqVar;
    }

    public final boolean zzl() {
        return (this.zzb & 8) != 0;
    }

    public final zzasw zzm() {
        zzasw zzaswVar = this.zzj;
        return zzaswVar == null ? zzasw.zzb() : zzaswVar;
    }
}
