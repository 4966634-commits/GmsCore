package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaem extends zzjjo implements zzjlh {
    private static final zzaem zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private zzjhx zze = zzjhx.zzb;

    static {
        zzaem zzaemVar = new zzaem();
        zzf = zzaemVar;
        zzjjo.zzaw(zzaem.class, zzaemVar);
    }

    private zzaem() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaek.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaem();
            case 2:
                return new zzael(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ည\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaem.class) {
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
}
