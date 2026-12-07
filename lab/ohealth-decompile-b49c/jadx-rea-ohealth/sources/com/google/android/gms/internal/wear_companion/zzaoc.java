package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaoc extends zzjjo implements zzjlh {
    private static final zzaoc zzl;
    private static volatile zzjlo zzm;
    private int zzb;
    private zzaof zze;
    private boolean zzj;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private zzjhx zzk = zzjhx.zzb;

    static {
        zzaoc zzaocVar = new zzaoc();
        zzl = zzaocVar;
        zzjjo.zzaw(zzaoc.class, zzaocVar);
    }

    private zzaoc() {
    }

    public final zzaof zza() {
        zzaof zzaofVar = this.zze;
        return zzaofVar == null ? zzaof.zzd() : zzaofVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaoa.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaoc();
            case 2:
                return new zzaob(bArr);
            case 3:
                return zzjjo.zzax(zzl, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ည\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                zzjlo zzjloVar = zzm;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaoc.class) {
                    try {
                        zzjjjVar = zzm;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzl);
                            zzm = zzjjjVar;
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

    public final String zzb() {
        return this.zzf;
    }

    public final String zzc() {
        return this.zzg;
    }

    public final String zzd() {
        return this.zzh;
    }

    public final String zze() {
        return this.zzi;
    }

    public final boolean zzg() {
        return this.zzj;
    }

    public final zzjhx zzh() {
        return this.zzk;
    }
}
