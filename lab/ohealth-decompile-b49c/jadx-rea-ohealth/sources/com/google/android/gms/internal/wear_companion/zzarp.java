package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzarp extends zzjjo implements zzjlh {
    private static final zzarp zzf;
    private static volatile zzjlo zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzarp zzarpVar = new zzarp();
        zzf = zzarpVar;
        zzjjo.zzaw(zzarp.class, zzarpVar);
    }

    private zzarp() {
    }

    public static zzark zza() {
        return (zzark) zzf.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzarh.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzarp();
            case 2:
                return new zzark(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zze", "zzb", zzarj.class, zzarm.class, zzaro.class});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzarp.class) {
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

    public final /* synthetic */ void zzb(zzarm zzarmVar) {
        zzarmVar.getClass();
        this.zze = zzarmVar;
        this.zzb = 2;
    }

    public final /* synthetic */ void zzc(zzaro zzaroVar) {
        zzaroVar.getClass();
        this.zze = zzaroVar;
        this.zzb = 3;
    }
}
