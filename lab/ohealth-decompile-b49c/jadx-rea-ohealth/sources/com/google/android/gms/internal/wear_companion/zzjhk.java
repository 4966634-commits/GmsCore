package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjhk extends zzjjo implements zzjlh {
    private static final zzjhk zze;
    private static volatile zzjlo zzf;
    private boolean zzb;

    static {
        zzjhk zzjhkVar = new zzjhk();
        zze = zzjhkVar;
        zzjjo.zzaw(zzjhk.class, zzjhkVar);
    }

    private zzjhk() {
    }

    public static zzjhk zzd() {
        return zze;
    }

    public static zzjhk zze(boolean z) {
        zzjhj zzjhjVar = (zzjhj) zze.zzar();
        if (!zzjhjVar.zza.zzal()) {
            zzjhjVar.zzN();
        }
        ((zzjhk) zzjhjVar.zza).zzb = true;
        return (zzjhk) zzjhjVar.zzR();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzjhi.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzjhk();
            case 2:
                return new zzjhj(bArr);
            case 3:
                return new zzjlt(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzjhk.class) {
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

    public final boolean zzc() {
        return this.zzb;
    }
}
