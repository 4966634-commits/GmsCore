package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzuy extends zzjjo implements zzjlh {
    private static final zzuy zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;

    static {
        zzuy zzuyVar = new zzuy();
        zzh = zzuyVar;
        zzjjo.zzaw(zzuy.class, zzuyVar);
    }

    private zzuy() {
    }

    public static zzux zzd() {
        return (zzux) zzh.zzar();
    }

    public static zzuy zze() {
        return zzh;
    }

    public final boolean zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzuw.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzuy();
            case 2:
                return new zzux(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzuy.class) {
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

    public final boolean zzb() {
        return this.zzf;
    }

    public final boolean zzc() {
        return this.zzg;
    }

    public final /* synthetic */ void zzg(boolean z) {
        this.zzb |= 1;
        this.zze = true;
    }

    public final /* synthetic */ void zzh(boolean z) {
        this.zzb |= 2;
        this.zzf = true;
    }

    public final /* synthetic */ void zzi(boolean z) {
        this.zzb |= 4;
        this.zzg = true;
    }
}
