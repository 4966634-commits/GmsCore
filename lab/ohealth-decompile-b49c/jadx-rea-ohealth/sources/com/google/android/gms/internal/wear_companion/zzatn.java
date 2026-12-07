package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzatn extends zzjjo implements zzjlh {
    private static final zzatn zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private zzjml zze;
    private zzjjr zzf;
    private zzjjr zzg;
    private zzjjr zzh;

    static {
        zzatn zzatnVar = new zzatn();
        zzi = zzatnVar;
        zzjjo.zzaw(zzatn.class, zzatnVar);
    }

    private zzatn() {
    }

    public static zzatm zza() {
        return (zzatm) zzi.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzatl.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzatn();
            case 2:
                return new zzatm(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzatn.class) {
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

    public final /* synthetic */ void zzb(zzjml zzjmlVar) {
        zzjmlVar.getClass();
        this.zze = zzjmlVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzc(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zzf = zzjjrVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzd(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zzg = zzjjrVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void zze(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zzh = zzjjrVar;
        this.zzb |= 8;
    }
}
