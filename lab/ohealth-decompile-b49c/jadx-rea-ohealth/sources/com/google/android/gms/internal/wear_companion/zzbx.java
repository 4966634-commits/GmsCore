package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbx extends zzjjo implements zzjlh {
    private static final zzbx zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private zzjhx zze = zzjhx.zzb;

    static {
        zzbx zzbxVar = new zzbx();
        zzf = zzbxVar;
        zzjjo.zzaw(zzbx.class, zzbxVar);
    }

    private zzbx() {
    }

    public static zzbw zzb() {
        return (zzbw) zzf.zzar();
    }

    public static zzbx zzc() {
        return zzf;
    }

    public final zzjhx zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbx();
            case 2:
                return new zzbw(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ည\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbx.class) {
                    try {
                        zzjjjVar = zzg;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzf);
                            zzg = zzjjjVar;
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

    public final /* synthetic */ void zzd(zzjhx zzjhxVar) {
        this.zzb |= 1;
        this.zze = zzjhxVar;
    }
}
