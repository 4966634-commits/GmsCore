package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzkv extends zzjjo implements zzjlh {
    private static final zzkv zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zzf;
    private String zze = "";
    private String zzg = "";

    static {
        zzkv zzkvVar = new zzkv();
        zzh = zzkvVar;
        zzjjo.zzaw(zzkv.class, zzkvVar);
    }

    private zzkv() {
    }

    public static zzku zzg() {
        return (zzku) zzh.zzar();
    }

    public static zzkv zzh() {
        return zzh;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzkt.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzkv();
            case 2:
                return new zzku(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzkv.class) {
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

    public final String zzb() {
        return this.zze;
    }

    public final int zzc() {
        return this.zzf;
    }

    public final boolean zzd() {
        return (this.zzb & 4) != 0;
    }

    public final String zze() {
        return this.zzg;
    }

    public final /* synthetic */ void zzi(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzj(int i) {
        this.zzb |= 2;
        this.zzf = i;
    }

    public final /* synthetic */ void zzk(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }
}
