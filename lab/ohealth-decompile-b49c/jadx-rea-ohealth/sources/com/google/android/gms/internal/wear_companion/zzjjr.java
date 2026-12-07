package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjjr extends zzjjo implements zzjlh {
    private static final zzjjr zze;
    private static volatile zzjlo zzf;
    private int zzb;

    static {
        zzjjr zzjjrVar = new zzjjr();
        zze = zzjjrVar;
        zzjjo.zzaw(zzjjr.class, zzjjrVar);
    }

    private zzjjr() {
    }

    public static zzjjr zzd() {
        return zze;
    }

    public static zzjjr zze(int i) {
        zzjjq zzjjqVar = (zzjjq) zze.zzar();
        if (!zzjjqVar.zza.zzal()) {
            zzjjqVar.zzN();
        }
        ((zzjjr) zzjjqVar.zza).zzb = i;
        return (zzjjr) zzjjqVar.zzR();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzjjp.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzjjr();
            case 2:
                return new zzjjq(bArr);
            case 3:
                return new zzjlt(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzjjr.class) {
                    try {
                        zzjjjVar = zzf;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zze);
                            zzf = zzjjjVar;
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

    public final int zzc() {
        return this.zzb;
    }
}
