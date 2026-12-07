package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzaou extends zzjjo implements zzjlh {
    private static final zzaou zzi;
    private static volatile zzjlo zzj;
    private int zzb;
    private long zze;
    private long zzf;
    private long zzg;
    private zzjkg zzh = zzjjo.zzaF();

    static {
        zzaou zzaouVar = new zzaou();
        zzi = zzaouVar;
        zzjjo.zzaw(zzaou.class, zzaouVar);
    }

    private zzaou() {
    }

    public static zzaou zzd(byte[] bArr) throws zzjkj {
        return (zzaou) zzjjo.zzaI(zzi, bArr);
    }

    public final long zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaos.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaou();
            case 2:
                return new zzaot(bArr);
            case 3:
                return zzjjo.zzax(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", zzaor.class});
            case 4:
                return zzi;
            case 5:
                zzjlo zzjloVar = zzj;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaou.class) {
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
        return this.zzg;
    }

    public final List zzc() {
        return this.zzh;
    }
}
