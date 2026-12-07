package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzrk extends zzjjo implements zzjlh {
    private static final zzrk zzf;
    private static volatile zzjlo zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzrk zzrkVar = new zzrk();
        zzf = zzrkVar;
        zzjjo.zzaw(zzrk.class, zzrkVar);
    }

    private zzrk() {
    }

    public static zzrf zza() {
        return (zzrf) zzf.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzrc.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzrk();
            case 2:
                return new zzrf(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zze", "zzb", zzrj.class, zzrh.class, zzre.class});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzrk.class) {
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

    public final /* synthetic */ void zzb(zzrj zzrjVar) {
        zzrjVar.getClass();
        this.zze = zzrjVar;
        this.zzb = 1;
    }

    public final /* synthetic */ void zzc(zzrh zzrhVar) {
        zzrhVar.getClass();
        this.zze = zzrhVar;
        this.zzb = 2;
    }

    public final /* synthetic */ void zzd(zzre zzreVar) {
        zzreVar.getClass();
        this.zze = zzreVar;
        this.zzb = 3;
    }
}
