package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzni extends zzjjo implements zzjlh {
    private static final zzni zzm;
    private static volatile zzjlo zzn;
    private int zzb;
    private boolean zzg;
    private int zzh;
    private int zzj;
    private int zzk;
    private boolean zzl;
    private String zze = "";
    private String zzf = "";
    private String zzi = "";

    static {
        zzni zzniVar = new zzni();
        zzm = zzniVar;
        zzjjo.zzaw(zzni.class, zzniVar);
    }

    private zzni() {
    }

    public static zzni zzg() {
        return zzm;
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzng.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzni();
            case 2:
                return new zznh(bArr);
            case 3:
                return zzjjo.zzax(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003င\u0005\u0004င\u0006\u0005ဇ\u0002\u0006ဇ\u0007\u0007င\u0003\bဈ\u0004", new Object[]{"zzb", "zze", "zzf", "zzj", "zzk", "zzg", "zzl", "zzh", "zzi"});
            case 4:
                return zzm;
            case 5:
                zzjlo zzjloVar = zzn;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzni.class) {
                    try {
                        zzjjjVar = zzn;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzm);
                            zzn = zzjjjVar;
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

    public final String zzb() {
        return this.zzf;
    }

    public final boolean zzc() {
        return this.zzg;
    }

    public final int zzd() {
        return this.zzh;
    }

    public final String zze() {
        return this.zzi;
    }
}
