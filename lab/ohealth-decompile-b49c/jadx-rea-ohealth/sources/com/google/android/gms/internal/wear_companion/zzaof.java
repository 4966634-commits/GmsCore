package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaof extends zzjjo implements zzjlh {
    private static final zzaof zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private String zze = "";
    private String zzf = "";

    static {
        zzaof zzaofVar = new zzaof();
        zzg = zzaofVar;
        zzjjo.zzaw(zzaof.class, zzaofVar);
    }

    private zzaof() {
    }

    public static zzaoe zzc() {
        return (zzaoe) zzg.zzar();
    }

    public static zzaof zzd() {
        return zzg;
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaod.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaof();
            case 2:
                return new zzaoe(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaof.class) {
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

    public final String zzb() {
        return this.zzf;
    }

    public final /* synthetic */ void zze(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzg(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }
}
