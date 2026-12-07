package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaxy extends zzjjo implements zzjlh {
    private static final zzaxy zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzjjr zze;
    private zzjhk zzf;
    private zzaxv zzg;

    static {
        zzaxy zzaxyVar = new zzaxy();
        zzh = zzaxyVar;
        zzjjo.zzaw(zzaxy.class, zzaxyVar);
    }

    private zzaxy() {
    }

    public final zzjjr zza() {
        zzjjr zzjjrVar = this.zze;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaxw.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaxy();
            case 2:
                return new zzaxx(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaxy.class) {
                    try {
                        zzjjjVar = zzi;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzh);
                            zzi = zzjjjVar;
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

    public final zzjhk zzb() {
        zzjhk zzjhkVar = this.zzf;
        return zzjhkVar == null ? zzjhk.zzd() : zzjhkVar;
    }
}
