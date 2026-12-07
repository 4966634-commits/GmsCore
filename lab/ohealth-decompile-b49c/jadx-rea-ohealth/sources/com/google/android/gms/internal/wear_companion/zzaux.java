package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzaux extends zzjjo implements zzjlh {
    private static final zzaux zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zze;
    private zzjjr zzf;
    private zzjkg zzg = zzjjo.zzaF();

    static {
        zzaux zzauxVar = new zzaux();
        zzh = zzauxVar;
        zzjjo.zzaw(zzaux.class, zzauxVar);
    }

    private zzaux() {
    }

    public static zzaux zzd() {
        return zzh;
    }

    public final zzauw zza() {
        int i = this.zze;
        zzauw zzauwVar = zzauw.UNKNOWN;
        zzauw zzauwVar2 = i != 0 ? i != 1 ? i != 2 ? null : zzauw.FAILURE : zzauw.SUCCESS : zzauw.UNKNOWN;
        return zzauwVar2 == null ? zzauw.UNRECOGNIZED : zzauwVar2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaut.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaux();
            case 2:
                return new zzauu(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\f\u0002ဉ\u0000\u0003\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", zzaum.class});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaux.class) {
                    try {
                        zzjjjVar = zzi;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzh);
                            zzi = zzjjjVar;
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

    public final zzjjr zzb() {
        zzjjr zzjjrVar = this.zzf;
        return zzjjrVar == null ? zzjjr.zzd() : zzjjrVar;
    }

    public final List zzc() {
        return this.zzg;
    }
}
