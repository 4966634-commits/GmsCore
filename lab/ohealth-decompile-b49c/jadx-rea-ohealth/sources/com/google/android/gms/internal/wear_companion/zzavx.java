package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzavx extends zzjjo implements zzjlh {
    private static final zzavx zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzjjr zze;
    private zzjjr zzf;

    static {
        zzavx zzavxVar = new zzavx();
        zzg = zzavxVar;
        zzjjo.zzaw(zzavx.class, zzavxVar);
    }

    private zzavx() {
    }

    public static zzavw zza() {
        return (zzavw) zzg.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzavv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzavx();
            case 2:
                return new zzavw(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzavx.class) {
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

    public final /* synthetic */ void zzb(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zze = zzjjrVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzc(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zzf = zzjjrVar;
        this.zzb |= 2;
    }
}
