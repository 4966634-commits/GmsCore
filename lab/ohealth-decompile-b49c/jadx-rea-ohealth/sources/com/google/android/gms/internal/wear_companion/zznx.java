package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zznx extends zzjjo implements zzjlh {
    private static final zznx zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private int zzf;
    private int zzg;
    private zzpq zzh;
    private String zze = "";
    private String zzi = "";

    static {
        zznx zznxVar = new zznx();
        zzj = zznxVar;
        zzjjo.zzaw(zznx.class, zznxVar);
    }

    private zznx() {
    }

    public static zznx zzb(byte[] bArr) throws zzjkj {
        return (zznx) zzjjo.zzaI(zzj, bArr);
    }

    public static zznt zzc() {
        return (zznt) zzj.zzar();
    }

    public final zzpq zza() {
        zzpq zzpqVar = this.zzh;
        return zzpqVar == null ? zzpq.zzd() : zzpqVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zznp.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zznx();
            case 2:
                return new zznt(bArr);
            case 3:
                int i2 = zzns.zza;
                zzjka zzjkaVar = zznr.zza;
                int i3 = zznw.zza;
                return zzjjo.zzax(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0004\u0002ဈ\u0000\u0003᠌\u0001\u0004᠌\u0002\u0005ဉ\u0003", new Object[]{"zzb", "zzi", "zze", "zzf", zzjkaVar, "zzg", zznv.zza, "zzh"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zznx.class) {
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

    public final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zze(zzpq zzpqVar) {
        zzpqVar.getClass();
        this.zzh = zzpqVar;
        this.zzb |= 8;
    }

    public final int zzh() {
        int iZzc = zzns.zzc(this.zzf);
        return iZzc == 0 ? zzns.zza : iZzc;
    }

    public final /* synthetic */ void zzi(int i) {
        this.zzf = zzns.zzb(i);
        this.zzb |= 2;
    }
}
