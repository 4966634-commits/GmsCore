package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzatk extends zzjjo implements zzjlh {
    private static final zzatk zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private zzjjr zze;
    private zzjhk zzf;
    private zzjjr zzg;
    private zzjjr zzh;
    private zzjml zzi;

    static {
        zzatk zzatkVar = new zzatk();
        zzj = zzatkVar;
        zzjjo.zzaw(zzatk.class, zzatkVar);
    }

    private zzatk() {
    }

    public static zzatj zza() {
        return (zzatj) zzj.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzati.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzatk();
            case 2:
                return new zzatj(bArr);
            case 3:
                return zzjjo.zzax(zzj, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzatk.class) {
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

    public final /* synthetic */ void zzb(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zze = zzjjrVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzc(zzjhk zzjhkVar) {
        zzjhkVar.getClass();
        this.zzf = zzjhkVar;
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

    public final /* synthetic */ void zzg(zzjml zzjmlVar) {
        zzjmlVar.getClass();
        this.zzi = zzjmlVar;
        this.zzb |= 16;
    }
}
