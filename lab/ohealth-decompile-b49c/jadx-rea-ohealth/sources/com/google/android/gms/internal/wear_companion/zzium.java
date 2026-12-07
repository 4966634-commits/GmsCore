package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzium extends zzjjo implements zzjlh {
    private static final zzium zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private String zze = "";
    private String zzf = "";

    static {
        zzium zziumVar = new zzium();
        zzg = zziumVar;
        zzjjo.zzaw(zzium.class, zziumVar);
    }

    private zzium() {
    }

    public static zziul zza() {
        return (zziul) zzg.zzar();
    }

    public static zzium zzb() {
        return zzg;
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
                return new zzium();
            case 2:
                return new zziul(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzium.class) {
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

    public final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }
}
