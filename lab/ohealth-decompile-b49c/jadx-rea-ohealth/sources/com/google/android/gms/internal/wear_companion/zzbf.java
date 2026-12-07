package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbf extends zzjjo implements zzjlh {
    private static final zzbf zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private int zze = 1;
    private zzbl zzf;
    private zzbu zzg;
    private zzbx zzh;
    private zzbo zzi;

    static {
        zzbf zzbfVar = new zzbf();
        zzj = zzbfVar;
        zzjjo.zzaw(zzbf.class, zzbfVar);
    }

    private zzbf() {
    }

    public static zzbf zze(byte[] bArr) throws zzjkj {
        return (zzbf) zzjjo.zzaI(zzj, bArr);
    }

    public static zzbb zzg() {
        return (zzbb) zzj.zzar();
    }

    public final boolean zza() {
        return (this.zzb & 4) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzba.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbf();
            case 2:
                return new zzbb(bArr);
            case 3:
                int i2 = zzbe.zza;
                return zzjjo.zzax(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"zzb", "zze", zzbd.zza, "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbf.class) {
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

    public final zzbu zzb() {
        zzbu zzbuVar = this.zzg;
        return zzbuVar == null ? zzbu.zza() : zzbuVar;
    }

    public final boolean zzc() {
        return (this.zzb & 8) != 0;
    }

    public final zzbx zzd() {
        zzbx zzbxVar = this.zzh;
        return zzbxVar == null ? zzbx.zzc() : zzbxVar;
    }

    public final /* synthetic */ void zzh(zzbl zzblVar) {
        zzblVar.getClass();
        this.zzf = zzblVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzi(zzbx zzbxVar) {
        zzbxVar.getClass();
        this.zzh = zzbxVar;
        this.zzb |= 8;
    }

    public final /* synthetic */ void zzk(int i) {
        this.zze = zzbe.zza(i);
        this.zzb |= 1;
    }
}
