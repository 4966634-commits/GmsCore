package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaor extends zzjjo implements zzjlh {
    private static final zzaor zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private String zze = "";
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        zzaor zzaorVar = new zzaor();
        zzi = zzaorVar;
        zzjjo.zzaw(zzaor.class, zzaorVar);
    }

    private zzaor() {
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaop.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaor();
            case 2:
                return new zzaoq(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ለ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaor.class) {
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

    public final long zzb() {
        return this.zzf;
    }

    public final long zzc() {
        return this.zzg;
    }
}
