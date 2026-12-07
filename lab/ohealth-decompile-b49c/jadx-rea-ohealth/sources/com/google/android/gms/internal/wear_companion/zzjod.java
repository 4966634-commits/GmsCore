package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjod extends zzjjo implements zzjlh {
    private static final zzjod zzq;
    private static volatile zzjlo zzr;
    private int zzb;
    private String zze = "";
    private zzjkg zzf = zzjjo.zzaF();
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private boolean zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;

    static {
        zzjod zzjodVar = new zzjod();
        zzq = zzjodVar;
        zzjjo.zzaw(zzjod.class, zzjodVar);
    }

    private zzjod() {
    }

    public static zzjod zzc() {
        return zzq;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzjob.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzjod();
            case 2:
                return new zzjoc(bArr);
            case 3:
                int i2 = zzjoa.zza;
                return zzjjo.zzax(zzq, "\u0004\f\u0000\u0001\u0001\f\f\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001a\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007ဈ\u0005\bဇ\u0006\t᠌\u0007\n᠌\b\u000bဌ\t\fဇ\n", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", zzjnz.zza, "zzn", zzioy.zza(), "zzo", "zzp"});
            case 4:
                return zzq;
            case 5:
                zzjlo zzjloVar = zzr;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzjod.class) {
                    try {
                        zzjjjVar = zzr;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzq);
                            zzr = zzjjjVar;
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
