package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzah extends zzjjo implements zzjlh {
    private static final zzah zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzjkg zze = zzjjo.zzaF();
    private int zzf;

    static {
        zzah zzahVar = new zzah();
        zzg = zzahVar;
        zzjjo.zzaw(zzah.class, zzahVar);
    }

    private zzah() {
    }

    public static zzah zzc(byte[] bArr) throws zzjkj {
        return (zzah) zzjjo.zzaI(zzg, bArr);
    }

    public final List zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaf.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzah();
            case 2:
                return new zzag(bArr);
            case 3:
                zzak zzakVar = zzak.UNKNOWN;
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002᠌\u0000", new Object[]{"zzb", "zze", zzab.class, "zzf", zzaj.zza});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzah.class) {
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

    public final zzak zzb() {
        zzak zzakVarZzb = zzak.zzb(this.zzf);
        return zzakVarZzb == null ? zzak.UNKNOWN : zzakVarZzb;
    }
}
