package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjml extends zzjjo implements zzjlh {
    private static final zzjml zze;
    private static volatile zzjlo zzf;
    private String zzb = "";

    static {
        zzjml zzjmlVar = new zzjml();
        zze = zzjmlVar;
        zzjjo.zzaw(zzjml.class, zzjmlVar);
    }

    private zzjml() {
    }

    public static zzjml zzd() {
        return zze;
    }

    public static zzjml zze(String str) {
        zzjmk zzjmkVar = (zzjmk) zze.zzar();
        if (!zzjmkVar.zza.zzal()) {
            zzjmkVar.zzN();
        }
        zzjml zzjmlVar = (zzjml) zzjmkVar.zza;
        str.getClass();
        zzjmlVar.zzb = str;
        return (zzjml) zzjmkVar.zzR();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzjmj.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzjml();
            case 2:
                return new zzjmk(bArr);
            case 3:
                return new zzjlt(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzjml.class) {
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

    public final String zzc() {
        return this.zzb;
    }
}
