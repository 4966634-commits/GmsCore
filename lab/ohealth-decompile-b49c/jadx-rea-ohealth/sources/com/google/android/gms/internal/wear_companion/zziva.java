package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zziva extends zzjjo implements zzjlh {
    private static final zziva zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private int zze;
    private String zzf = "";

    static {
        zziva zzivaVar = new zziva();
        zzg = zzivaVar;
        zzjjo.zzaw(zziva.class, zzivaVar);
    }

    private zziva() {
    }

    public static zziuw zza() {
        return (zziuw) zzg.zzar();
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
                return new zziva();
            case 2:
                return new zziuw(bArr);
            case 3:
                int i2 = zziuz.zza;
                return zzjjo.zzax(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zze", zziuy.zza, "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zziva.class) {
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

    public final /* synthetic */ void zzb(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }
}
