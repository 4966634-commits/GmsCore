package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbbd extends zzjjo implements zzjlh {
    private static final zzbbd zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private String zze = "";
    private int zzf;
    private int zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        zzbbd zzbbdVar = new zzbbd();
        zzj = zzbbdVar;
        zzjjo.zzaw(zzbbd.class, zzbbdVar);
    }

    private zzbbd() {
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbay.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbbd();
            case 2:
                return new zzbaz(bArr);
            case 3:
                zzbbc zzbbcVar = zzbbc.SECURITY_UNKNOWN;
                return zzjjo.zzax(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003င\u0002\u0004ဇ\u0003\u0005ဇ\u0004", new Object[]{"zzb", "zze", "zzf", zzbbb.zza, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbbd.class) {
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

    public final zzbbc zzb() {
        zzbbc zzbbcVarZzb = zzbbc.zzb(this.zzf);
        return zzbbcVarZzb == null ? zzbbc.SECURITY_UNKNOWN : zzbbcVarZzb;
    }

    public final int zzc() {
        return this.zzg;
    }

    public final boolean zzd() {
        return this.zzh;
    }

    public final boolean zze() {
        return this.zzi;
    }
}
