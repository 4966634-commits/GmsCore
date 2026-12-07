package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzajb extends zzjjo implements zzjlh {
    private static final zzajb zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzajb zzajbVar = new zzajb();
        zzf = zzajbVar;
        zzjjo.zzaw(zzajb.class, zzajbVar);
    }

    private zzajb() {
    }

    public static zzaix zza() {
        return (zzaix) zzf.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaiw.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzajb();
            case 2:
                return new zzaix(bArr);
            case 3:
                zzaja zzajaVar = zzaja.UNKNOWN;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzaiz.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzajb.class) {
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

    public final /* synthetic */ void zzb(zzaja zzajaVar) {
        this.zze = zzajaVar.zza();
        this.zzb |= 1;
    }
}
