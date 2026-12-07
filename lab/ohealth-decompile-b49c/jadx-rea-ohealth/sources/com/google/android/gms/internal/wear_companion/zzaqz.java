package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaqz extends zzjjo implements zzjlh {
    private static final zzaqz zzf;
    private static volatile zzjlo zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzaqz zzaqzVar = new zzaqz();
        zzf = zzaqzVar;
        zzjjo.zzaw(zzaqz.class, zzaqzVar);
    }

    private zzaqz() {
    }

    public static zzaqz zzg(byte[] bArr) throws zzjkj {
        return (zzaqz) zzjjo.zzaI(zzf, bArr);
    }

    public static zzaqy zzh() {
        return (zzaqy) zzf.zzar();
    }

    public final boolean zza() {
        return this.zzb == 1;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaqx.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaqz();
            case 2:
                return new zzaqy(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zze", "zzb", zzash.class, zzasm.class, zzasa.class});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaqz.class) {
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

    public final boolean zzb() {
        return this.zzb == 2;
    }

    public final zzasm zzc() {
        return this.zzb == 2 ? (zzasm) this.zze : zzasm.zzj();
    }

    public final boolean zzd() {
        return this.zzb == 3;
    }

    public final zzasa zze() {
        return this.zzb == 3 ? (zzasa) this.zze : zzasa.zzn();
    }

    public final /* synthetic */ void zzi(zzash zzashVar) {
        zzashVar.getClass();
        this.zze = zzashVar;
        this.zzb = 1;
    }
}
