package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzapd extends zzjjo implements zzjlh {
    private static final zzapd zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private int zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private zzjkg zzi = zzjjo.zzaF();

    static {
        zzapd zzapdVar = new zzapd();
        zzj = zzapdVar;
        zzjjo.zzaw(zzapd.class, zzapdVar);
    }

    private zzapd() {
    }

    public static zzapd zzc(byte[] bArr) throws zzjkj {
        return (zzapd) zzjjo.zzaI(zzj, bArr);
    }

    public final long zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzapb.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzapd();
            case 2:
                return new zzapc(bArr);
            case 3:
                return zzjjo.zzax(zzj, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004င\u0003\u0005Ț", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzapd.class) {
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

    public final List zzb() {
        return this.zzi;
    }
}
