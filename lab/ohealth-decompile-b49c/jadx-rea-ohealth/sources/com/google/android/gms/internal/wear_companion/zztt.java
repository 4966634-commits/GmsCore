package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zztt extends zzjjo implements zzjlh {
    private static final zztt zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        zztt zzttVar = new zztt();
        zzi = zzttVar;
        zzjjo.zzaw(zztt.class, zzttVar);
    }

    private zztt() {
    }

    public static zzts zze() {
        return (zzts) zzi.zzar();
    }

    public static zztt zzg() {
        return zzi;
    }

    public final boolean zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zztr.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zztt();
            case 2:
                return new zzts(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zztt.class) {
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

    public final boolean zzb() {
        return this.zzf;
    }

    public final boolean zzc() {
        return this.zzg;
    }

    public final boolean zzd() {
        return this.zzh;
    }

    public final /* synthetic */ void zzh(boolean z) {
        this.zzb |= 1;
        this.zze = true;
    }

    public final /* synthetic */ void zzi(boolean z) {
        this.zzb |= 2;
        this.zzf = true;
    }

    public final /* synthetic */ void zzj(boolean z) {
        this.zzb |= 4;
        this.zzg = true;
    }

    public final /* synthetic */ void zzk(boolean z) {
        this.zzb |= 8;
        this.zzh = true;
    }
}
