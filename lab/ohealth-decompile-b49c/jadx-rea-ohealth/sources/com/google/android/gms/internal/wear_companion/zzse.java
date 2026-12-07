package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzse extends zzjjo implements zzjlh {
    private static final zzse zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private boolean zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        zzse zzseVar = new zzse();
        zzi = zzseVar;
        zzjjo.zzaw(zzse.class, zzseVar);
    }

    private zzse() {
    }

    public static zzsd zza() {
        return (zzsd) zzi.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzsc.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzse();
            case 2:
                return new zzsd(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzse.class) {
                    try {
                        zzjjjVar = zzj;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzi);
                            zzj = zzjjjVar;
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

    public final /* synthetic */ void zzb(boolean z) {
        this.zzb |= 1;
        this.zze = z;
    }

    public final /* synthetic */ void zzc(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzd(String str) {
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void zze(String str) {
        str.getClass();
        this.zzb |= 8;
        this.zzh = str;
    }
}
