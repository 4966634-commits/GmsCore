package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzamu extends zzjjo implements zzjlh {
    private static final zzamu zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private zzaml zze;

    static {
        zzamu zzamuVar = new zzamu();
        zzf = zzamuVar;
        zzjjo.zzaw(zzamu.class, zzamuVar);
    }

    private zzamu() {
    }

    public static zzamu zzb(byte[] bArr) throws zzjkj {
        return (zzamu) zzjjo.zzaI(zzf, bArr);
    }

    public final zzaml zza() {
        zzaml zzamlVar = this.zze;
        return zzamlVar == null ? zzaml.zzc() : zzamlVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzams.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzamu();
            case 2:
                return new zzamt(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzamu.class) {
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
