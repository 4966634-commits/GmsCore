package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzapk extends zzjjo implements zzjlh {
    private static final zzapk zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzapk zzapkVar = new zzapk();
        zzf = zzapkVar;
        zzjjo.zzaw(zzapk.class, zzapkVar);
    }

    private zzapk() {
    }

    public static zzapj zza() {
        return (zzapj) zzf.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzapi.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzapk();
            case 2:
                return new zzapj(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzapk.class) {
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

    public final /* synthetic */ void zzb(zzapr zzaprVar) {
        this.zze = zzaprVar.zza();
        this.zzb |= 1;
    }
}
