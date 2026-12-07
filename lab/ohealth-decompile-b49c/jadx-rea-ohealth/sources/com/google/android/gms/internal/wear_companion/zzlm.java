package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzlm extends zzjjo implements zzjlh {
    private static final zzlm zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzlm zzlmVar = new zzlm();
        zzf = zzlmVar;
        zzjjo.zzaw(zzlm.class, zzlmVar);
    }

    private zzlm() {
    }

    public static zzlm zzc(byte[] bArr) throws zzjkj {
        return (zzlm) zzjjo.zzaI(zzf, bArr);
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzlh.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzlm();
            case 2:
                return new zzli(bArr);
            case 3:
                zzll zzllVar = zzll.UNKNOWN;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzlk.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzlm.class) {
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

    public final zzll zzb() {
        zzll zzllVarZzb = zzll.zzb(this.zze);
        return zzllVarZzb == null ? zzll.UNKNOWN : zzllVarZzb;
    }
}
