package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzagt extends zzjjo implements zzjlh {
    private static final zzagt zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private long zze;
    private String zzf = "";

    static {
        zzagt zzagtVar = new zzagt();
        zzg = zzagtVar;
        zzjjo.zzaw(zzagt.class, zzagtVar);
    }

    private zzagt() {
    }

    public static zzags zza() {
        return (zzags) zzg.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzagr.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzagt();
            case 2:
                return new zzags(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0002\u0005\u0002\u0000\u0000\u0000\u0002ဂ\u0000\u0005ဈ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzagt.class) {
                    try {
                        zzjjjVar = zzh;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzg);
                            zzh = zzjjjVar;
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

    public final /* synthetic */ void zzb(long j) {
        this.zzb |= 1;
        this.zze = j;
    }

    public final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }
}
