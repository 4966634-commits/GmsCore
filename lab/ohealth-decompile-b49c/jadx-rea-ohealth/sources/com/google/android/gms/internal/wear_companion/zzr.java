package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzr extends zzjjo implements zzjlh {
    private static final zzr zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzv zze;
    private long zzf;

    static {
        zzr zzrVar = new zzr();
        zzg = zzrVar;
        zzjjo.zzaw(zzr.class, zzrVar);
    }

    private zzr() {
    }

    public static zzr zzd(byte[] bArr) throws zzjkj {
        return (zzr) zzjjo.zzaI(zzg, bArr);
    }

    public static zzq zze() {
        return (zzq) zzg.zzar();
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzp.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzr();
            case 2:
                return new zzq(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzr.class) {
                    try {
                        zzjjjVar = zzh;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzg);
                            zzh = zzjjjVar;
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

    public final zzv zzb() {
        zzv zzvVar = this.zze;
        return zzvVar == null ? zzv.zzp() : zzvVar;
    }

    public final long zzc() {
        return this.zzf;
    }

    public final /* synthetic */ void zzg(zzv zzvVar) {
        zzvVar.getClass();
        this.zze = zzvVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzh(long j) {
        this.zzb |= 2;
        this.zzf = j;
    }
}
