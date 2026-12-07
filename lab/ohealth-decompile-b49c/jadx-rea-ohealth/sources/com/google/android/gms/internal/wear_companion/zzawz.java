package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzawz extends zzjjo implements zzjlh {
    private static final zzawz zzk;
    private static volatile zzjlo zzl;
    private int zzb;
    private zzbaq zzi;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private zzjkg zzj = zzjjo.zzaF();

    static {
        zzawz zzawzVar = new zzawz();
        zzk = zzawzVar;
        zzjjo.zzaw(zzawz.class, zzawzVar);
    }

    private zzawz() {
    }

    public static zzawz zzi(byte[] bArr) throws zzjkj {
        return (zzawz) zzjjo.zzaI(zzk, bArr);
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzawx.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzawz();
            case 2:
                return new zzawy(bArr);
            case 3:
                return zzjjo.zzax(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဉ\u0004\u0006\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzhu.class});
            case 4:
                return zzk;
            case 5:
                zzjlo zzjloVar = zzl;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzawz.class) {
                    try {
                        zzjjjVar = zzl;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzk);
                            zzl = zzjjjVar;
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

    public final String zzc() {
        return this.zzg;
    }

    public final String zzd() {
        return this.zzh;
    }

    public final boolean zze() {
        return (this.zzb & 16) != 0;
    }

    public final zzbaq zzg() {
        zzbaq zzbaqVar = this.zzi;
        return zzbaqVar == null ? zzbaq.zzc() : zzbaqVar;
    }

    public final List zzh() {
        return this.zzj;
    }
}
