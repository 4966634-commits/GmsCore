package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzzs extends zzjjo implements zzzw {
    private static final zzzs zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private String zze = "";
    private zzjkg zzf = zzjjo.zzaF();
    private zzzv zzg;

    static {
        zzzs zzzsVar = new zzzs();
        zzh = zzzsVar;
        zzjjo.zzaw(zzzs.class, zzzsVar);
    }

    private zzzs() {
    }

    public static zzzs zze() {
        return zzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzzw
    public final boolean zza() {
        return (this.zzb & 2) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzzq.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzzs();
            case 2:
                return new zzzr(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဉ\u0001", new Object[]{"zzb", "zze", "zzf", zzzm.class, "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzzs.class) {
                    try {
                        zzjjjVar = zzi;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzh);
                            zzi = zzjjjVar;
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

    @Override // com.google.android.gms.internal.wear_companion.zzzw
    public final zzzv zzb() {
        zzzv zzzvVar = this.zzg;
        return zzzvVar == null ? zzzv.zzb() : zzzvVar;
    }

    public final String zzc() {
        return this.zze;
    }

    public final List zzd() {
        return this.zzf;
    }
}
