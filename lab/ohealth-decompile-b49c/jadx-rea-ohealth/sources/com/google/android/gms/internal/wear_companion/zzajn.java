package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzajn extends zzjjo implements zzjlh {
    private static final zzajn zzb;
    private static volatile zzjlo zze;

    static {
        zzajn zzajnVar = new zzajn();
        zzb = zzajnVar;
        zzjjo.zzaw(zzajn.class, zzajnVar);
    }

    private zzajn() {
    }

    public static zzajn zza(byte[] bArr) throws zzjkj {
        return (zzajn) zzjjo.zzaI(zzb, bArr);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzajl.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzajn();
            case 2:
                return new zzajm(bArr);
            case 3:
                return zzjjo.zzax(zzb, "\u0001\u0000", null);
            case 4:
                return zzb;
            case 5:
                zzjlo zzjloVar = zze;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzajn.class) {
                    try {
                        zzjjjVar = zze;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzb);
                            zze = zzjjjVar;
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
