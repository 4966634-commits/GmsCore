package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zziys extends zzjjo implements zzjlh {
    private static final zziys zzl;
    private static volatile zzjlo zzm;
    private int zzb;
    private int zze = 0;
    private Object zzf;
    private zzium zzg;
    private zzizf zzh;
    private zzivv zzi;
    private zziup zzj;
    private zziur zzk;

    static {
        zziys zziysVar = new zziys();
        zzl = zziysVar;
        zzjjo.zzaw(zziys.class, zziysVar);
    }

    private zziys() {
    }

    public static zziun zzc() {
        return (zziun) zzl.zzar();
    }

    public static zziun zzd(zziys zziysVar) {
        zzjji zzjjiVarZzar = zzl.zzar();
        zzjjiVarZzar.zzS(zziysVar);
        return (zziun) zzjjiVarZzar;
    }

    public final zziye zza() {
        return this.zze == 6 ? (zziye) this.zzf : zziye.zzi();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzitv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zziys();
            case 2:
                return new zziun(bArr);
            case 3:
                return zzjjo.zzax(zzl, "\u0004\u001a\u0001\u0001\u0001\u001b\u001a\u0000\u0000\u0000\u0001<\u0000\u0002ဉ\u0001\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000\rဉ\u0000\u000e<\u0000\u000fဉ\u0002\u0010ဉ\u0003\u0011<\u0000\u0012<\u0000\u0013<\u0000\u0014<\u0000\u0015<\u0000\u0016<\u0000\u0017<\u0000\u0019<\u0000\u001a<\u0000\u001bဉ\u0004", new Object[]{"zzf", "zze", "zzb", zzixc.class, "zzh", zzizn.class, zzizl.class, zzizj.class, zziye.class, zziym.class, zzixi.class, zziuk.class, zziwg.class, zziyi.class, zzivt.class, "zzg", zziyk.class, "zzi", "zzj", zzivh.class, zzixe.class, zziyr.class, zzivr.class, zziwe.class, zziwc.class, zzivx.class, zzixg.class, zzixt.class, "zzk"});
            case 4:
                return zzl;
            case 5:
                zzjlo zzjloVar = zzm;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zziys.class) {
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

    public final zzium zzb() {
        zzium zziumVar = this.zzg;
        return zziumVar == null ? zzium.zzb() : zziumVar;
    }

    public final /* synthetic */ void zze(zzixc zzixcVar) {
        zzixcVar.getClass();
        this.zzf = zzixcVar;
        this.zze = 1;
    }

    public final /* synthetic */ void zzg(zziye zziyeVar) {
        zziyeVar.getClass();
        this.zzf = zziyeVar;
        this.zze = 6;
    }

    public final /* synthetic */ void zzh(zziuk zziukVar) {
        zziukVar.getClass();
        this.zzf = zziukVar;
        this.zze = 9;
    }

    public final /* synthetic */ void zzi(zziwg zziwgVar) {
        zziwgVar.getClass();
        this.zzf = zziwgVar;
        this.zze = 10;
    }

    public final /* synthetic */ void zzj(zzivh zzivhVar) {
        zzivhVar.getClass();
        this.zzf = zzivhVar;
        this.zze = 17;
    }

    public final /* synthetic */ void zzk(zzixt zzixtVar) {
        zzixtVar.getClass();
        this.zzf = zzixtVar;
        this.zze = 26;
    }

    public final /* synthetic */ void zzl(zzium zziumVar) {
        zziumVar.getClass();
        this.zzg = zziumVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzm(zziur zziurVar) {
        zziurVar.getClass();
        this.zzk = zziurVar;
        this.zzb |= 16;
    }
}
