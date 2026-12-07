package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaqn extends zzjjo implements zzjlh {
    private static final zzaqn zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzjml zze;
    private zzjjr zzf;
    private zzjhk zzg;

    static {
        zzaqn zzaqnVar = new zzaqn();
        zzh = zzaqnVar;
        zzjjo.zzaw(zzaqn.class, zzaqnVar);
    }

    private zzaqn() {
    }

    public static zzaqn zzd(byte[] bArr) throws zzjkj {
        return (zzaqn) zzjjo.zzaI(zzh, bArr);
    }

    public final zzjml zza() {
        zzjml zzjmlVar = this.zze;
        return zzjmlVar == null ? zzjml.zzd() : zzjmlVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaql.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaqn();
            case 2:
                return new zzaqm(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaqn.class) {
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

    public final zzjjr zzb() {
        zzjjr zzjjrVar = this.zzf;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }

    public final zzjhk zzc() {
        zzjhk zzjhkVar = this.zzg;
        return zzjhkVar == null ? zzjhk.zzd() : zzjhkVar;
    }
}
