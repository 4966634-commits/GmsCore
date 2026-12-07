package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzvo extends zzjjo implements zzjlh {
    private static final zzvo zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzjkg zze = zzjjo.zzaF();
    private String zzf = "";

    static {
        zzvo zzvoVar = new zzvo();
        zzg = zzvoVar;
        zzjjo.zzaw(zzvo.class, zzvoVar);
    }

    private zzvo() {
    }

    public static zzvo zzd() {
        return zzg;
    }

    public final List zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzvm.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzvo();
            case 2:
                return new zzvn(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000", new Object[]{"zzb", "zze", zzyd.class, "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzvo.class) {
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

    public final boolean zzb() {
        return (this.zzb & 1) != 0;
    }

    public final String zzc() {
        return this.zzf;
    }
}
