package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaru extends zzjjo implements zzjlh {
    private static final zzaru zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzarp zze;
    private zzjjr zzf;
    private zzjjr zzg;

    static {
        zzaru zzaruVar = new zzaru();
        zzh = zzaruVar;
        zzjjo.zzaw(zzaru.class, zzaruVar);
    }

    private zzaru() {
    }

    public static zzart zza() {
        return (zzart) zzh.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzars.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaru();
            case 2:
                return new zzart(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaru.class) {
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

    public final /* synthetic */ void zzb(zzarp zzarpVar) {
        zzarpVar.getClass();
        this.zze = zzarpVar;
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
}
