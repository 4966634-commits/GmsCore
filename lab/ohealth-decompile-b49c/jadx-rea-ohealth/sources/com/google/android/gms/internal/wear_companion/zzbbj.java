package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbbj extends zzjjo implements zzjlh {
    private static final zzbbj zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzbbj zzbbjVar = new zzbbj();
        zzf = zzbbjVar;
        zzjjo.zzaw(zzbbj.class, zzbbjVar);
    }

    private zzbbj() {
    }

    public static zzbbi zza() {
        return (zzbbi) zzf.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbbh.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbbj();
            case 2:
                return new zzbbi(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbbj.class) {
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

    public final /* synthetic */ void zzb(int i) {
        this.zzb |= 1;
        this.zze = i;
    }
}
