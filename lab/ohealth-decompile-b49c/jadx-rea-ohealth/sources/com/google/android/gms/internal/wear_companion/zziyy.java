package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zziyy extends zzjjo implements zzjlh {
    private static final zziyy zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        zziyy zziyyVar = new zziyy();
        zzj = zziyyVar;
        zzjjo.zzaw(zziyy.class, zziyyVar);
    }

    private zziyy() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzitv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zziyy();
            case 2:
                return new zziyx(bArr);
            case 3:
                return zzjjo.zzax(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဋ\u0002\u0003ဋ\u0003\u0004ဋ\u0004\u0005ဈ\u0001", new Object[]{"zzb", "zze", "zzg", "zzh", "zzi", "zzf"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zziyy.class) {
                    try {
                        zzjjjVar = zzk;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzj);
                            zzk = zzjjjVar;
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
