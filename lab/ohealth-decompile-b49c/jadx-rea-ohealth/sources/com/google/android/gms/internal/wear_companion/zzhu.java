package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzhu extends zzjjo implements zzjlh {
    private static final zzhu zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzjjr zze;
    private zzjml zzf;
    private zzjjr zzg;

    static {
        zzhu zzhuVar = new zzhu();
        zzh = zzhuVar;
        zzjjo.zzaw(zzhu.class, zzhuVar);
    }

    private zzhu() {
    }

    public static zzht zzd() {
        return (zzht) zzh.zzar();
    }

    public final zzjjr zza() {
        zzjjr zzjjrVar = this.zze;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzhs.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzhu();
            case 2:
                return new zzht(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzhu.class) {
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

    public final zzjml zzb() {
        zzjml zzjmlVar = this.zzf;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    public final zzjjr zzc() {
        zzjjr zzjjrVar = this.zzg;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }

    public final /* synthetic */ void zze(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zze = zzjjrVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzg(zzjml zzjmlVar) {
        zzjmlVar.getClass();
        this.zzf = zzjmlVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzh(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zzg = zzjjrVar;
        this.zzb |= 4;
    }
}
