package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzanw extends zzjjo implements zzjlh {
    private static final zzanw zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzaof zze;
    private int zzf;
    private zzjhx zzg = zzjhx.zzb;

    static {
        zzanw zzanwVar = new zzanw();
        zzh = zzanwVar;
        zzjjo.zzaw(zzanw.class, zzanwVar);
    }

    private zzanw() {
    }

    public static zzanv zzd() {
        return (zzanv) zzh.zzar();
    }

    public final zzaof zza() {
        zzaof zzaofVar = this.zze;
        return zzaofVar == null ? zzaof.zzd() : zzaofVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzanu.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzanw();
            case 2:
                return new zzanv(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0003ည\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzanw.class) {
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

    public final int zzb() {
        return this.zzf;
    }

    public final zzjhx zzc() {
        return this.zzg;
    }

    public final /* synthetic */ void zze(zzaof zzaofVar) {
        zzaofVar.getClass();
        this.zze = zzaofVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzg(int i) {
        this.zzb |= 2;
        this.zzf = i;
    }

    public final /* synthetic */ void zzh(zzjhx zzjhxVar) {
        this.zzb |= 4;
        this.zzg = zzjhxVar;
    }
}
