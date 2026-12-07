package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaro extends zzjjo implements zzjlh {
    private static final zzaro zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private zzjml zze;

    static {
        zzaro zzaroVar = new zzaro();
        zzf = zzaroVar;
        zzjjo.zzaw(zzaro.class, zzaroVar);
    }

    private zzaro() {
    }

    public static zzarn zza() {
        return (zzarn) zzf.zzar();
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
                return new zzaro();
            case 2:
                return new zzarn(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaro.class) {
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

    public final /* synthetic */ void zzb(zzjml zzjmlVar) {
        zzjmlVar.getClass();
        this.zze = zzjmlVar;
        this.zzb |= 1;
    }
}
