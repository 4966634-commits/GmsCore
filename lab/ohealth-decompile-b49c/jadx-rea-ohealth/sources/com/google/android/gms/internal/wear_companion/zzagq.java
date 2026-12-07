package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzagq extends zzjjo implements zzjlh {
    private static final zzagq zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private int zze;
    private long zzf;

    static {
        zzagq zzagqVar = new zzagq();
        zzg = zzagqVar;
        zzjjo.zzaw(zzagq.class, zzagqVar);
    }

    private zzagq() {
    }

    public static zzagm zzc() {
        return (zzagm) zzg.zzar();
    }

    public static zzagq zzd() {
        return zzg;
    }

    public final zzagp zza() {
        zzagp zzagpVarZzb = zzagp.zzb(this.zze);
        return zzagpVarZzb == null ? zzagp.TYPE_UNKNOWN : zzagpVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzagl.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzagq();
            case 2:
                return new zzagm(bArr);
            case 3:
                zzagp zzagpVar = zzagp.TYPE_UNKNOWN;
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zze", zzago.zza, "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzagq.class) {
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

    public final long zzb() {
        return this.zzf;
    }

    public final /* synthetic */ void zze(zzagp zzagpVar) {
        this.zze = zzagpVar.zza();
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzg(long j) {
        this.zzb |= 2;
        this.zzf = j;
    }
}
