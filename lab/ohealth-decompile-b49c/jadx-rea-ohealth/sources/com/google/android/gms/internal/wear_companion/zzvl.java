package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzvl extends zzjjo implements zzjlh {
    private static final zzvl zzf;
    private static volatile zzjlo zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzvl zzvlVar = new zzvl();
        zzf = zzvlVar;
        zzjjo.zzaw(zzvl.class, zzvlVar);
    }

    private zzvl() {
    }

    public final zzwl zza() {
        return this.zzb == 1 ? (zzwl) this.zze : zzwl.zzb();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzvi.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzvl();
            case 2:
                return new zzvj(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\f\u0001\u0000\u0001\f\f\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000", new Object[]{"zze", "zzb", zzwl.class, zzzd.class, zzzg.class, zzxp.class, zzxs.class, zzxm.class, zzza.class, zzuk.class, zzty.class, zzyx.class, zztq.class, zzxv.class});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzvl.class) {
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

    public final zzxp zzb() {
        return this.zzb == 4 ? (zzxp) this.zze : zzxp.zzb();
    }

    public final zzza zzc() {
        return this.zzb == 7 ? (zzza) this.zze : zzza.zzb();
    }

    public final zzyx zzd() {
        return this.zzb == 10 ? (zzyx) this.zze : zzyx.zzb();
    }

    public final zztq zze() {
        return this.zzb == 11 ? (zztq) this.zze : zztq.zzc();
    }

    public final zzxv zzg() {
        return this.zzb == 12 ? (zzxv) this.zze : zzxv.zzb();
    }

    public final int zzi() {
        int i = this.zzb;
        int i2 = zzvk.zza;
        switch (i) {
            case 0:
                return zzvk.zzm;
            case 1:
                return zzvk.zza;
            case 2:
                return zzvk.zzb;
            case 3:
                return zzvk.zzc;
            case 4:
                return zzvk.zzd;
            case 5:
                return zzvk.zze;
            case 6:
                return zzvk.zzf;
            case 7:
                return zzvk.zzg;
            case 8:
                return zzvk.zzh;
            case 9:
                return zzvk.zzi;
            case 10:
                return zzvk.zzj;
            case 11:
                return zzvk.zzk;
            case 12:
                return zzvk.zzl;
            default:
                return 0;
        }
    }
}
