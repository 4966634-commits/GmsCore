package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzzm extends zzjjo implements zzjlh {
    private static final zzzm zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private String zze = "";
    private zzyi zzf;
    private zzyl zzg;
    private zzzp zzh;

    static {
        zzzm zzzmVar = new zzzm();
        zzi = zzzmVar;
        zzjjo.zzaw(zzzm.class, zzzmVar);
    }

    private zzzm() {
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzzk.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzzm();
            case 2:
                return new zzzl(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzzm.class) {
                    try {
                        zzjjjVar = zzj;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzi);
                            zzj = zzjjjVar;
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

    public final zzyi zzb() {
        zzyi zzyiVar = this.zzf;
        return zzyiVar == null ? zzyi.zzA() : zzyiVar;
    }

    public final zzyl zzc() {
        zzyl zzylVar = this.zzg;
        return zzylVar == null ? zzyl.zzC() : zzylVar;
    }

    public final zzzp zzd() {
        zzzp zzzpVar = this.zzh;
        return zzzpVar == null ? zzzp.zzg() : zzzpVar;
    }
}
